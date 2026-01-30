const API_BASE_URL = "http://localhost:8080/api";

export const createUser = async (user) => {
    const response = await fetch(`${API_BASE_URL}/users`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
        },
        body: JSON.stringify(user),
    });
    if (!response.ok) {
        throw new Error(await response.text());
    }
    return response.json();
};

export const getUser = async (id) => {
    const response = await fetch(`${API_BASE_URL}/users/${id}`);
    if (!response.ok) {
        throw new Error("User not found");
    }
    return response.json();
};

export const upgradePlan = async (userId, planType) => {
    const response = await fetch(`${API_BASE_URL}/users/${userId}/plan`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json",
        },
        body: JSON.stringify({ planType }),
    });
    if (!response.ok) {
        throw new Error(await response.text());
    }
    return response.json();
};

export const getVideos = async (userId) => {
    let url = `${API_BASE_URL}/videos/accessible`;
    if (userId) {
        url += `?userId=${userId}`;
    }
    const response = await fetch(url);
    if (!response.ok) {
        throw new Error("Failed to search videos");
    }
    return response.json();
};
