INSERT INTO timeDeposits (id, planType, openedDate, lastInterestAppliedDate, balance) VALUES
    (1, 'basic',   DATE '2024-01-01', NULL, 1000.00),
    (2, 'student', DATE '2024-01-01', NULL, 1200.00),
    (3, 'premium', DATE '2024-01-01', NULL, 10000.00);

INSERT INTO withdrawals (id, timeDepositId, amount, date) VALUES
    (1, 1, 50.00, DATE '2024-02-01');
