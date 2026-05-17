DROP TABLE IF EXISTS `bonus_records`;
DROP TABLE IF EXISTS `performance_reviews`;
DROP TABLE IF EXISTS `employees`;

CREATE TABLE `employees` (
    employee_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    designation VARCHAR(100) NOT NULL,
    base_salary DECIMAL(15, 2) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'EMPLOYEE',
    password VARCHAR(255) NOT NULL,
    last_promotion_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE `performance_reviews` (
    review_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    employee_id BIGINT NOT NULL,
    review_year INT NOT NULL,
    task_completion DECIMAL(5,2) NOT NULL,
    attendance DECIMAL(5,2) NOT NULL,
    team_collaboration DECIMAL(5,2) NOT NULL,
    problem_solving DECIMAL(5,2) NOT NULL,
    communication DECIMAL(5,2) NOT NULL,
    leadership DECIMAL(5,2) NOT NULL,
    client_satisfaction DECIMAL(5,2) NOT NULL,
    total_kpi_score DECIMAL(5,2),
    reviewed_by BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (employee_id) REFERENCES `employees`(employee_id) ON DELETE CASCADE
);

CREATE TABLE `bonus_records` (
    bonus_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    employee_id BIGINT NOT NULL,
    review_year INT NOT NULL,
    total_kpi_score DECIMAL(5,2) NOT NULL,
    category VARCHAR(20) NOT NULL,
    bonus_percentage DECIMAL(5,2) NOT NULL,
    bonus_amount DECIMAL(15,2) NOT NULL,
    total_compensation DECIMAL(15,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (employee_id) REFERENCES `employees`(employee_id) ON DELETE CASCADE
);
