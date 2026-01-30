TP CONTRÔLE – STREAMING MVC
POO AVANCÉE - BACHELOR 2 - INFORMATIQUE
________________________________________
CONTEXTE
Vous devez concevoir et implémenter une plateforme de streaming vidéo fonctionnant
selon un modèle d'abonnement par niveaux. La plateforme gère des utilisateurs qui
s'inscrivent avec un plan d'abonnement (Free, Basic ou Premium). Chaque utilisateur
possède un identifiant unique, une adresse email, et un plan d'abonnement actuel
qui détermine son accès au catalogue. Le catalogue contient des vidéos, chacune
ayant un titre, une qualité (480p, 720p, 4K), et surtout un plan minimum requis pour
être accessible. Une vidéo "Premium" n'est visible que pour les utilisateurs ayant
souscrit au plan Premium, tandis qu'un utilisateur "Basic" peut accéder à toutes les
vidéos marquées Free ou Basic, mais pas aux vidéos Premium. Chaque plan
d'abonnement possède des caractéristiques : un type (Free, Basic, Premium), un prix
mensuel, et une description.
Pour gérer efficacement la création des différents types de plans (FreePlan, BasicPlan,
PremiumPlan), vous utiliserez le Factory Pattern. Au lieu de créer directement des
objets dans votre code éparpillé, vous passerez par une fabrique unique
(SubscriptionFactory) qui crée l'instance appropriée selon le type demandé. Cette
approche centralise la création, rend le code plus maintenable, et facilite l'évolution
future.
L'application respectera strictement le pattern MVC (Model-View-Controller) : la
View (StreamingUI) gère uniquement l'affichage menu et la saisie utilisateur via la
console, sans logique métier ; les Controllers (vous en créerez 2 distincts avec des
responsabilités bien séparées) orchestrent les opérations en coordonnant la View et le
Model, mais sans contenir de logique métier directe ; le Model contient les classes
métier (User pour les utilisateurs, Video pour les vidéos, les interfaces et
implémentations des plans), les services (VideoService gère la logique de filtrage des
vidéos), et les repositories (stockage en mémoire des utilisateurs et vidéos). L'injection
de dépendances garantit que chaque classe reçoit ses dépendances via le
constructeur, pas par new en dur.
Votre conception doit permettre aux utilisateurs de créer un compte avec un plan,
consulter le catalogue complet de vidéos, voir uniquement les vidéos auxquelles ils ont
accès selon leur plan actuel, afficher les détails de leur abonnement (type, prix,
description), et éventuellement changer de plan. Les données sont stockées en
mémoire (pas de base de données persistante).
________________________________________
FONCTIONNALITÉS À IMPLÉMENTER
1. Créer un utilisateur avec un plan d'abonnement (Free, Basic ou Premium)
2. Afficher toutes les vidéos du catalogue
3. Afficher les vidéos accessibles selon le plan de l'utilisateur
4. Afficher le plan actuel de l'utilisateur (type, prix, description)
5. Changer de plan d'un utilisateur
Interface utilisateur
- Menu console simple avec plusieurs options
- Input/output via Scanner et println
- Pas besoin de GUI graphique
________________________________________
ARCHITECTURE : MVC OBLIGATOIRE AVEC 2 CONTROLLERS DISTINCTS
Votre application DOIT respecter le pattern MVC avec 2 controllers distincts ayant
chacun une responsabilité unique :
Les 2 Controllers et leurs responsabilités
1. UserManagementController s'occupe de TOUT ce qui concerne les utilisateurs :
- Créer un nouvel utilisateur (vérifier qu'il n'existe pas en doublon)
- Récupérer les données d'un utilisateur
- Changer le plan d'abonnement d'un utilisateur
- Il interagit directement avec UserRepository (le seul qui communique avec la BD
utilisateurs)
- C'est le "gestionnaire des utilisateurs". Toute action liée aux utilisateurs passe
par lui.
2. StreamingController s'occupe de TOUT ce qui concerne le streaming et le
catalogue de vidéos :
- Afficher les vidéos accessibles selon le plan de l'utilisateur actuel
- Retourner le catalogue complet de vidéos
- Filtrer les contenus selon les droits d'accès
- Gérer l'utilisateur "courant" en session
- Il interagit avec VideoService (la logique métier du streaming) et utilise
UserManagementController pour les opérations utilisateur
- Il ne parle jamais directement avec UserRepository
- C'est l'"orchestrateur du streaming". Toute action de visualisation et filtrage
passe par lui.
________________________________________
PARTIE 1 :
- Dessinez le diagramme UML qui représentera votre système sur Draw.io (ou
autre logiciel ou photo si papier).
- Expliquer en quelques lignes le diagramme dans un fichier Word
PARTIE 2 :
(Avant de créer votre projet, assurez vous d’avoir sélectionner « maven » comme cidessous)
CLASSES À CRÉER
COUCHE 1 : MODÈLES DE DONNÉES
PlanType.java (Énumération)
Énumération pour représenter les 3 types de plans disponibles.
À faire :
- Créer l'énumération avec les 3 valeurs : FREE, BASIC, PREMIUM
________________________________________
Subscription.java (Interface)
Interface définissant le contrat pour tous les plans d'abonnement. Tous les plans (Free,
Basic, Premium) implémenteront cette interface.
À faire :
- Déclarer une interface avec 3 méthodes abstraites
- Ces méthodes doivent retourner le type de plan, le prix mensuel, et la
description
Implémentations :
- FreePlan.java : Implémentation pour le plan gratuit (prix 0, description
appropriée)
- BasicPlan.java : Implémentation pour le plan basique (prix 9.99, description
appropriée)
- PremiumPlan.java : Implémentation pour le plan premium (prix 15.99,
description appropriée)
________________________________________
User.java
Représente un utilisateur de la plateforme avec ses informations et son plan
d'abonnement actuel.
À faire :
- Créer la classe avec 3 attributs : id (String), email (String), subscription
(Subscription)
- Implémenter un constructeur qui initialise ces attributs
- Implémenter les getters pour lire id, email, subscription
- Implémenter un setter pour changer le plan d'abonnement
________________________________________
Video.java
Représente une vidéo du catalogue avec ses métadonnées et les conditions d'accès.
À faire :
- Créer la classe avec 4 attributs : id (String), title (String), quality (String),
requiredPlan (PlanType)
- Implémenter un constructeur qui initialise ces attributs
- Implémenter des getters pour lire ces attributs
- Implémenter toString() pour afficher la vidéo de manière lisible
________________________________________
COUCHE 2 : PATTERNS & SERVICES
SubscriptionFactory.java
Usine centralisée pour créer les plans d'abonnement. Au lieu de faire new BasicPlan()
partout dans le code, on passe par cette fabrique qui retourne l'instance appropriée
selon le type demandé.
À faire :
- Créer une classe avec une méthode statique
- Cette méthode prend un PlanType en paramètre et retourne la bonne
implémentation (FreePlan, BasicPlan ou PremiumPlan)
- Gérer le cas invalide avec une exception (Bonus)
________________________________________
VideoRepository.java
Accès et stockage des vidéos en mémoire. Ce repository encapsule le stockage et offre
des méthodes pour récupérer les vidéos.
À faire :
- Créer la classe avec une List<Video> en attribut
- Initialiser avec les 6 vidéos de test :
V1: Breaking Bad - 480p - FREE
V2: The Crown - 720p - BASIC
V3: Stranger Things - 1080p - BASIC
V4: The Midnight Club - 4K - PREMIUM
V5: Narcos - 480p - FREE
V6: Avatar 2 - 4K – PREMIUM
- Implémenter une méthode pour retourner toutes les vidéos
- Implémenter une méthode pour retourner les vidéos accessibles selon un plan
donné (ex: un utilisateur BASIC voit les vidéos FREE et BASIC)
________________________________________
UserRepository.java
Persistance des utilisateurs en mémoire. Ce repository gère le stockage des utilisateurs
créés et permet de les retrouver.
À faire :
- Créer la classe avec une Map<String, User> en attribut
- Implémenter une méthode pour sauvegarder un utilisateur
- Implémenter une méthode pour récupérer un utilisateur par id (retourner
Optional pour gérer le cas "non trouvé")
________________________________________
VideoService.java
Logique métier pour les vidéos. Cette classe contient la logique de filtrage des vidéos
accessibles selon le plan d'un utilisateur.
À faire :
- Créer la classe avec injection de VideoRepository en constructeur
- Implémenter une méthode pour obtenir toutes les vidéos
- Implémenter une méthode pour obtenir les vidéos accessibles pour un
utilisateur donné
________________________________________
COUCHE 3 : EXCEPTIONS
UserAlreadyExistsException.java
Exception levée quand on essaie de créer un utilisateur avec un id qui existe déjà.
À faire :
- Créer l'exception qui hérite d'Exception
________________________________________
UserNotFoundException.java
Exception levée quand on cherche un utilisateur qui n'existe pas dans le système.
À faire :
- Créer l'exception qui hérite d'Exception
________________________________________
COUCHE 4 : CONTROLLERS
UserManagementController.java (Controller 1 - Gestion utilisateurs)
Responsable de la création, récupération, et modification des utilisateurs. Ce controller
gère tout ce qui concerne les utilisateurs (création avec vérification de doublons,
récupération, changement de plan).
À faire :
- Créer la classe avec injection de UserRepository en constructeur
- Implémenter une méthode pour créer un utilisateur (avec gestion des doublons,
lever exception si id existe)
- Implémenter une méthode pour récupérer un utilisateur (lever exception si pas
trouvé)
- Implémenter une méthode pour changer le plan d'un utilisateur existant
________________________________________
StreamingController.java (Controller 2 - Orchestration du streaming)
Responsable de l'orchestration du streaming. Ce controller coordonne VideoService et
UserManagementController, gère l'utilisateur courant, et fournit les données à la View
sans logique métier.
À faire :
- Créer la classe avec injection de VideoService et UserManagementController en
constructeur
- Implémenter une méthode pour créer un utilisateur et le définir comme
utilisateur courant (utiliser UserManagementController)
- Implémenter une méthode pour retourner l'utilisateur courant
- Implémenter une méthode pour obtenir toutes les vidéos (utiliser VideoService)
- Implémenter une méthode pour obtenir les vidéos accessibles de l'utilisateur
courant (utiliser VideoService)
________________________________________
COUCHE 5 : VIEW
StreamingUI.java
Interface utilisateur console. Aucune logique métier ici, juste affichage et saisie.
Chaque action appelle le StreamingController pour récupérer les données à afficher.
À faire :
- Créer la classe avec injection de StreamingController en constructeur
- Implémenter une méthode start() qui :
- Affiche un message de bienvenue
- Crée un utilisateur au démarrage
- Lance une boucle menu avec les 4-5 options principales
- Implémenter des méthodes privées pour chaque option du menu (afficher toutes
les vidéos, afficher les vidéos accessibles, afficher le plan, etc.)
________________________________________
COUCHE 6 : POINT D'ENTRÉE
Main.java
Initialise tout et lance l'application. Point de départ unique.
À faire :
- Créer les instances des repositories, services, controllers dans le bon ordre
- Appliquer l'injection de dépendances
- Lancer ui.start()
________________________________________
TESTS JUNIT (Minimum 7 tests)
Pour les tests unitaires ajouter le bloc de dépendances dans votre fichier pom.xml
qui se trouve à la racine du projet et de synchroniser votre pom.xml :
<dependencies>
 <dependency>
 <groupId>org.junit.jupiter</groupId>
 <artifactId>junit-jupiter</artifactId>
 <version>5.10.0</version>
 <scope>test</scope>
 </dependency>
 </dependencies>
Créer StreamingTest.java avec des tests pour :
- Subscription Factory : Vérifier que la factory crée les bons plans
- User Creation : Vérifier qu'on peut créer un utilisateur
- User Already Exists : Vérifier qu'on ne peut pas créer deux utilisateurs avec le
même id
- User Not Found : Vérifier qu'on a une exception si on cherche un utilisateur
inexistant
- Accessible Videos - FREE : Vérifier qu'un utilisateur FREE ne voit que les vidéos
FREE
- Accessible Videos - BASIC : Vérifier qu'un utilisateur BASIC voit FREE et BASIC
- Accessible Videos - PREMIUM : Vérifier qu'un utilisateur PREMIUM voit toutes les
vidéos
BONUS (optionnels)
- BONUS 1 : Observer Pattern
- Implémenter un système de notifications quand un utilisateur change de plan.
- BONUS 2 : Persistance fichier CSV
- Sauvegarder et charger les utilisateurs depuis un fichier.
LIVRABLES
- Votre dossier src compressé en zip + Diagramme UML en image (png, jpeg)
- Nommer le : Nom1_Nom2_TP_Streaming.zip
- 1 dépôt par groupe