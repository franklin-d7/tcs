/**
 * Domain validation rules for the Client aggregate.
 * Pure functions — zero framework dependencies.
 * Each function returns null when valid, or an error message string when invalid.
 */

export function validateClientName(value: string): string | null {
    if (!value || value.trim().length === 0) return 'Name is required';
    if (/\d/.test(value)) return 'Name must not contain numbers';
    return null;
}

export function validateClientGender(value: string): string | null {
    if (!value || value.trim().length === 0) return 'Gender is required';
    if (/[^a-zA-ZáéíóúÁÉÍÓÚüÜñÑ\s]/.test(value)) return 'Gender must only contain letters';
    return null;
}

export function validateClientAge(value: number | null | undefined): string | null {
    if (value === null || value === undefined) return 'Age is required';
    if (!Number.isInteger(value)) return 'Age must be a whole number';
    if (value < 1 || value > 120) return 'Age must be between 1 and 120';
    return null;
}

export function validateClientPhone(value: string): string | null {
    if (!value || value.trim().length === 0) return 'Phone is required';
    if (/\D/.test(value)) return 'Phone must only contain digits';
    if (value.length < 7) return 'Phone must have at least 7 digits';
    return null;
}

export function validateClientAddress(value: string): string | null {
    if (!value || value.trim().length === 0) return 'Address is required';
    if (value.trim().length < 5) return 'Address must be at least 5 characters';
    return null;
}

export function validateClientPassword(value: string): string | null {
    if (!value || value.length === 0) return 'Password is required';
    if (value.length < 6) return 'Password must be at least 6 characters';
    return null;
}
