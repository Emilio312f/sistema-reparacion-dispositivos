export const API_CONFIG = {
    BASE_URL: 'http://localhost:8080/api',
    ENDPOINTS: {
        AUTH: {
            LOGIN: '/auth/signin',
            REGISTER: '/auth/signup',
            REFRESH: '/auth/refresh'
        },
        USERS: {
            PROFILE: '/auth/profile',
            UPDATE_PROFILE: '/auth/profile'
        },
        TECHNICIANS: {
            LIST: '/technicians',
            PROFILE: '/technicians/profile',
            SPECIALTIES: '/technicians/specialties'
        },
        SERVICES: {
            LIST: '/services',
            CREATE: '/services',
            UPDATE: '/services',
            DELETE: '/services'
        },
        ORDERS: {
            LIST: '/orders',
            CREATE: '/orders',
            UPDATE: '/orders',
            CANCEL: '/orders/cancel'
        },
        REVIEWS: {
            LIST: '/reviews',
            CREATE: '/reviews'
        }
    }
};

export const TOKEN_CONFIG = {
    ACCESS_TOKEN_KEY: 'access_token',
    REFRESH_TOKEN_KEY: 'refresh_token',
    USER_DATA_KEY: 'user_data'
};