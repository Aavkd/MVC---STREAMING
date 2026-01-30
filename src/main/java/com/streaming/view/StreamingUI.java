package com.streaming.view;

import com.streaming.controller.StreamingController;
import com.streaming.exception.UserAlreadyExistsException;
import com.streaming.factory.SubscriptionFactory;
import com.streaming.model.PlanType;
import com.streaming.model.Subscription;
import com.streaming.model.User;
import com.streaming.model.Video;

import java.util.List;
import java.util.Scanner;

public class StreamingUI {
    private final StreamingController controller;
    private final Scanner scanner;

    public StreamingUI(StreamingController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        displayWelcome();
        createUser();
        runMenuLoop();
    }

    private void displayWelcome() {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║     Bienvenue sur StreamingApp             ║");
        System.out.println("║     Votre plateforme de streaming          ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println();
    }

    private void createUser() {
        System.out.println("=== Création de votre compte ===");
        System.out.println();

        System.out.print("Entrez votre ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Entrez votre email: ");
        String email = scanner.nextLine().trim();

        System.out.println();
        System.out.println("Choisissez votre plan d'abonnement:");
        System.out.println("1. FREE   - Gratuit (Accès limité)");
        System.out.println("2. BASIC  - 9.99€/mois (Contenu standard)");
        System.out.println("3. PREMIUM - 15.99€/mois (Tout le catalogue en 4K)");
        System.out.print("Votre choix (1-3): ");

        PlanType planType = readPlanChoice();
        Subscription subscription = SubscriptionFactory.create(planType);

        try {
            controller.createAndSetCurrentUser(id, email, subscription);
            System.out.println();
            System.out.println("✓ Compte créé avec succès!");
            System.out.println("  Plan: " + subscription.getType() + " - " + subscription.getDescription());
            System.out.println();
        } catch (UserAlreadyExistsException e) {
            System.out.println("✗ Erreur: " + e.getMessage());
            System.out.println("Veuillez réessayer avec un autre ID.");
            createUser();
        }
    }

    private PlanType readPlanChoice() {
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            choice = 1;
        }

        return switch (choice) {
            case 2 -> PlanType.BASIC;
            case 3 -> PlanType.PREMIUM;
            default -> PlanType.FREE;
        };
    }

    private void runMenuLoop() {
        boolean running = true;

        while (running) {
            displayMenu();
            int choice = readMenuChoice();

            switch (choice) {
                case 1 -> showAllVideos();
                case 2 -> showAccessibleVideos();
                case 3 -> showSubscription();
                case 4 -> changePlan();
                case 5 -> {
                    System.out.println("Au revoir!");
                    running = false;
                }
                default -> System.out.println("Option invalide. Veuillez réessayer.");
            }
            System.out.println();
        }
    }

    private void displayMenu() {
        System.out.println("=== Menu Principal ===");
        System.out.println("1. Afficher toutes les vidéos");
        System.out.println("2. Afficher les vidéos accessibles");
        System.out.println("3. Afficher mon abonnement");
        System.out.println("4. Changer de plan");
        System.out.println("5. Quitter");
        System.out.print("Votre choix: ");
    }

    private int readMenuChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void showAllVideos() {
        System.out.println();
        System.out.println("=== Catalogue complet ===");
        List<Video> videos = controller.getAllVideos();
        displayVideoList(videos);
    }

    private void showAccessibleVideos() {
        System.out.println();
        System.out.println("=== Vidéos accessibles avec votre plan ===");
        List<Video> videos = controller.getAccessibleVideos();
        if (videos.isEmpty()) {
            System.out.println("Aucune vidéo accessible avec votre plan actuel.");
        } else {
            displayVideoList(videos);
        }
    }

    private void displayVideoList(List<Video> videos) {
        System.out.println("┌────────────────────────────────────────────────┐");
        for (Video video : videos) {
            System.out.printf("│ %-46s │%n", video.toString());
        }
        System.out.println("└────────────────────────────────────────────────┘");
        System.out.println("Total: " + videos.size() + " vidéo(s)");
    }

    private void showSubscription() {
        System.out.println();
        System.out.println("=== Votre abonnement ===");
        User user = controller.getCurrentUser();
        Subscription sub = user.getSubscription();

        System.out.println("Email: " + user.getEmail());
        System.out.println("Plan: " + sub.getType());
        System.out.println("Prix: " + sub.getPrice() + "€/mois");
        System.out.println("Description: " + sub.getDescription());
    }

    private void changePlan() {
        System.out.println();
        System.out.println("=== Changer de plan ===");
        System.out.println("Plan actuel: " + controller.getCurrentUser().getSubscription().getType());
        System.out.println();
        System.out.println("Choisissez votre nouveau plan:");
        System.out.println("1. FREE   - Gratuit");
        System.out.println("2. BASIC  - 9.99€/mois");
        System.out.println("3. PREMIUM - 15.99€/mois");
        System.out.print("Votre choix (1-3): ");

        PlanType newPlanType = readPlanChoice();
        Subscription newSubscription = SubscriptionFactory.create(newPlanType);

        controller.getCurrentUser().setSubscription(newSubscription);

        System.out.println("✓ Plan mis à jour: " + newSubscription.getType());
        System.out.println("  " + newSubscription.getDescription());
    }
}
