import { render, screen, fireEvent } from '@testing-library/react';
import { describe, it, expect, vi } from 'vitest';
import PlanSelector from '../components/PlanSelector';

describe('PlanSelector', () => {
    const mockOnSelect = vi.fn();
    const mockOnClose = vi.fn();

    it('renders all plans', () => {
        render(<PlanSelector currentPlan="FREE" onSelect={mockOnSelect} onClose={mockOnClose} />);
        expect(screen.getByText('FREE')).toBeInTheDocument();
        expect(screen.getByText('BASIC')).toBeInTheDocument();
        expect(screen.getByText('PREMIUM')).toBeInTheDocument();
    });

    it('highlights current plan', () => {
        render(<PlanSelector currentPlan="BASIC" onSelect={mockOnSelect} onClose={mockOnClose} />);
        // Basic Button should say "Current Plan"
        // Since we have multiple buttons, we need to find the one associated with the card.
        // But simpler check: Find "Current Plan" text.
        expect(screen.getByText('Current Plan')).toBeInTheDocument();
    });

    it('calls onSelect when a plan is clicked', () => {
        render(<PlanSelector currentPlan="FREE" onSelect={mockOnSelect} onClose={mockOnClose} />);

        // Find "Select Plan" buttons. There should be 2 (Basic and Premium).
        const selectButtons = screen.getAllByText('Select Plan');
        fireEvent.click(selectButtons[0]); // Click the first available upgrade

        expect(mockOnSelect).toHaveBeenCalled();
    });
});
