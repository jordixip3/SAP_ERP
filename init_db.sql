-- SAP ERP Database Schema
-- SQLite Database Initialization Script

-- Users table for authentication
CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT UNIQUE NOT NULL,
    password_hash TEXT NOT NULL,
    role TEXT NOT NULL CHECK(role IN ('ADMIN', 'USER', 'MANAGER')),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Employees table (HR Module)
CREATE TABLE IF NOT EXISTS employees (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    first_name TEXT NOT NULL,
    last_name TEXT NOT NULL,
    department TEXT NOT NULL,
    position TEXT NOT NULL,
    salary REAL NOT NULL,
    hire_date DATE NOT NULL,
    email TEXT UNIQUE,
    phone TEXT,
    status TEXT DEFAULT 'ACTIVE' CHECK(status IN ('ACTIVE', 'INACTIVE', 'TERMINATED'))
);

-- Accounts table (FI Module)
CREATE TABLE IF NOT EXISTS accounts (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    account_number TEXT UNIQUE NOT NULL,
    account_name TEXT NOT NULL,
    account_type TEXT NOT NULL CHECK(account_type IN ('ASSET', 'LIABILITY', 'EQUITY', 'REVENUE', 'EXPENSE')),
    balance REAL DEFAULT 0.0,
    currency TEXT DEFAULT 'EUR'
);

-- Transactions table (FI Module)
CREATE TABLE IF NOT EXISTS transactions (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    transaction_date DATE NOT NULL,
    account_id INTEGER NOT NULL,
    description TEXT NOT NULL,
    debit REAL DEFAULT 0.0,
    credit REAL DEFAULT 0.0,
    reference TEXT,
    created_by INTEGER,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (account_id) REFERENCES accounts(id),
    FOREIGN KEY (created_by) REFERENCES users(id)
);

-- Materials table (MM Module)
CREATE TABLE IF NOT EXISTS materials (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    material_code TEXT UNIQUE NOT NULL,
    material_name TEXT NOT NULL,
    description TEXT,
    category TEXT NOT NULL,
    unit_of_measure TEXT NOT NULL,
    unit_price REAL NOT NULL,
    reorder_level INTEGER DEFAULT 0
);

-- Inventory table (MM Module)
CREATE TABLE IF NOT EXISTS inventory (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    material_id INTEGER NOT NULL,
    warehouse TEXT NOT NULL,
    quantity INTEGER NOT NULL,
    last_update DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (material_id) REFERENCES materials(id)
);

-- Insert default admin user (password: admin123)
INSERT OR IGNORE INTO users (username, password_hash, role) 
VALUES ('admin', 'admin123', 'ADMIN');

-- Insert sample employees
INSERT OR IGNORE INTO employees (first_name, last_name, department, position, salary, hire_date, email, phone)
VALUES 
    ('John', 'Smith', 'IT', 'Developer', 45000.00, '2023-01-15', 'john.smith@saperp.com', '+34-600-111-111'),
    ('Maria', 'Garcia', 'HR', 'HR Manager', 55000.00, '2022-06-20', 'maria.garcia@saperp.com', '+34-600-222-222'),
    ('Carlos', 'Lopez', 'Finance', 'Accountant', 48000.00, '2023-03-10', 'carlos.lopez@saperp.com', '+34-600-333-333');

-- Insert sample accounts
INSERT OR IGNORE INTO accounts (account_number, account_name, account_type, balance)
VALUES 
    ('1000', 'Cash', 'ASSET', 50000.00),
    ('1100', 'Accounts Receivable', 'ASSET', 25000.00),
    ('2000', 'Accounts Payable', 'LIABILITY', 15000.00),
    ('3000', 'Capital', 'EQUITY', 100000.00),
    ('4000', 'Sales Revenue', 'REVENUE', 85000.00),
    ('5000', 'Salaries Expense', 'EXPENSE', 45000.00);

-- Insert sample materials
INSERT OR IGNORE INTO materials (material_code, material_name, description, category, unit_of_measure, unit_price, reorder_level)
VALUES 
    ('MAT001', 'Office Chair', 'Ergonomic office chair', 'Furniture', 'UNIT', 150.00, 10),
    ('MAT002', 'Laptop', 'Business laptop 15 inch', 'Electronics', 'UNIT', 899.00, 5),
    ('MAT003', 'Paper A4', 'White paper 80g/m2', 'Supplies', 'BOX', 4.50, 50);

-- Insert sample inventory
INSERT OR IGNORE INTO inventory (material_id, warehouse, quantity)
VALUES 
    (1, 'Main Warehouse', 25),
    (2, 'Main Warehouse', 15),
    (3, 'Main Warehouse', 120);
