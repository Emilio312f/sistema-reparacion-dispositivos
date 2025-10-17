export interface User {
    id: number;
    username: string;
    email: string;
    firstName: string;
    lastName: string;
    phone?: string;
    role: UserRole;
    isActive: boolean;
    createdAt: Date;
    updatedAt: Date;
}

export enum UserRole {
    CLIENT = 'CLIENT',
    TECHNICIAN = 'TECHNICIAN',
    ADMIN = 'ADMIN'
}

export interface LoginRequest {
    usernameOrEmail: string;
    password: string;
}

export interface RegisterRequest {
    username: string;
    email: string;
    password: string;
    firstName: string;
    lastName: string;
    phone?: string;
    role: UserRole;
}

export interface AuthResponse {
    accessToken: string;
    refreshToken: string;
    tokenType: string;
    expiresIn: number;
    user: UserResponse;
}

export interface UserResponse {
    id: number;
    username: string;
    email: string;
    firstName: string;
    lastName: string;
    phone?: string;
    role: UserRole;
    isActive: boolean;
}

export interface TechnicianProfile {
    id: number;
    userId: number;
    description: string;
    experienceYears: number;
    hourlyRate: number;
    location: string;
    isAvailable: boolean;
    rating: number;
    totalReviews: number;
    specialties: Specialty[];
    createdAt: Date;
    updatedAt: Date;
}

export interface Specialty {
    id: number;
    name: string;
    description?: string;
}

export interface Service {
    id: number;
    technicianId: number;
    title: string;
    description: string;
    price: number;
    estimatedDuration: number;
    specialty: Specialty;
    isActive: boolean;
    createdAt: Date;
    updatedAt: Date;
}

export interface ServiceOrder {
    id: number;
    clientId: number;
    serviceId: number;
    technicianId: number;
    description: string;
    scheduledDate: Date;
    status: OrderStatus;
    totalAmount: number;
    paymentStatus: PaymentStatus;
    createdAt: Date;
    updatedAt: Date;
    // Related objects
    client?: UserResponse;
    technician?: UserResponse;
    service?: Service;
}

export enum OrderStatus {
    PENDING = 'PENDING',
    CONFIRMED = 'CONFIRMED',
    IN_PROGRESS = 'IN_PROGRESS',
    COMPLETED = 'COMPLETED',
    CANCELLED = 'CANCELLED'
}

export enum PaymentStatus {
    PENDING = 'PENDING',
    PAID = 'PAID',
    REFUNDED = 'REFUNDED'
}

export interface Review {
    id: number;
    orderId: number;
    clientId: number;
    technicianId: number;
    rating: number;
    comment?: string;
    createdAt: Date;
    // Related objects
    client?: UserResponse;
    technician?: UserResponse;
    order?: ServiceOrder;
}

export interface ApiResponse<T> {
    success: boolean;
    message: string;
    data?: T;
    errors?: string[];
}