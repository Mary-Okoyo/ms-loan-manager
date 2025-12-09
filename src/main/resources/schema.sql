INSERT INTO chart_of_accounts_types (id, type_name, status) VALUES
(1, 'Balance Sheet', 'Active'),
(2, 'Income Statement', 'Active');


INSERT INTO chart_of_accounts_categories (id, type, category_name, status) VALUES
(1, 1, 'Assets', 'Active'),
(2, 1, 'Liabilities', 'Active'),
(3, 2, 'Incomes', 'Active'),
(4, 2, 'Expenses', 'Active'),
(5, 1, 'Equity', 'Active');


INSERT INTO chart_of_accounts_sub_categories (id, category_id, sub_category_name, status) VALUES
(1, 1, 'Fixed Assets', 'Active'),
(2, 1, 'Current Assets', 'Active'),
(3, 1, 'Other Assets', 'Active'),
(4, 2, 'Current Liabilities', 'Active'),
(5, 2, 'Long Term Liabilities', 'Active'),
(6, 3, 'Operating Income', 'Active'),
(7, 3, 'Other Operating Income', 'Active'),
(8, 4, 'Admin Expenses', 'Active'),
(9, 4, 'Other Operating Expenses', 'Active'),
(10, 5, 'Retained Earnings', 'Active');


INSERT INTO currencies (id, name) VALUES
(1, 'KES'),
(2, 'UGX'),
(3, 'USD');