CREATE DATABASE IF NOT EXISTS skillsphere;
USE skillsphere;

-- =========================================================
-- 1. USERS
-- =========================================================

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100),
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);

-- =========================================================
-- 2. ROLES
-- =========================================================

CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

-- =========================================================
-- 3. USER ROLES
-- =========================================================

CREATE TABLE user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,

    PRIMARY KEY (user_id, role_id),

    CONSTRAINT fk_user_roles_user
        FOREIGN KEY (user_id) REFERENCES users(id),

    CONSTRAINT fk_user_roles_role
        FOREIGN KEY (role_id) REFERENCES roles(id)
);

-- =========================================================
-- 4. STUDENTS
-- =========================================================

CREATE TABLE students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    student_code VARCHAR(50) NOT NULL UNIQUE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_students_user
        FOREIGN KEY (user_id) REFERENCES users(id)
);

-- =========================================================
-- 5. TRAINERS
-- =========================================================

CREATE TABLE trainers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    trainer_code VARCHAR(50) NOT NULL UNIQUE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_trainers_user
        FOREIGN KEY (user_id) REFERENCES users(id)
);

-- =========================================================
-- 6. COURSES
-- =========================================================

CREATE TABLE courses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    duration INT,
    fee DECIMAL(12,2),
    prerequisites TEXT,
    learning_objectives TEXT,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);

-- =========================================================
-- 7. COURSE MODULES
-- =========================================================

CREATE TABLE course_modules (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_id BIGINT NOT NULL,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    order_number INT NOT NULL,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_modules_course
        FOREIGN KEY (course_id) REFERENCES courses(id),

    CONSTRAINT uq_course_module_order
        UNIQUE (course_id, order_number)
);

-- =========================================================
-- 8. TOPICS
-- =========================================================

CREATE TABLE topics (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    module_id BIGINT NOT NULL,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    order_number INT NOT NULL,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_topics_module
        FOREIGN KEY (module_id) REFERENCES course_modules(id),

    CONSTRAINT uq_topic_order
        UNIQUE (module_id, order_number)
);

-- =========================================================
-- 9. COURSE MATERIALS
-- =========================================================

CREATE TABLE course_materials (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    topic_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    file_path VARCHAR(500),
    material_type VARCHAR(50),

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_material_topic
        FOREIGN KEY (topic_id) REFERENCES topics(id)
);

-- =========================================================
-- 10. BATCHES
-- =========================================================

CREATE TABLE batches (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    batch_code VARCHAR(100) NOT NULL UNIQUE,
    course_id BIGINT NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    mode VARCHAR(30) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_batch_course
        FOREIGN KEY (course_id) REFERENCES courses(id)
);

-- =========================================================
-- 11. BATCH STUDENTS
-- =========================================================

CREATE TABLE batch_students (
    batch_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,
    enrolled_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

    PRIMARY KEY (batch_id, student_id),

    CONSTRAINT fk_batch_students_batch
        FOREIGN KEY (batch_id) REFERENCES batches(id),

    CONSTRAINT fk_batch_students_student
        FOREIGN KEY (student_id) REFERENCES students(id)
);

-- =========================================================
-- 12. BATCH TRAINERS
-- =========================================================

CREATE TABLE batch_trainers (
    batch_id BIGINT NOT NULL,
    trainer_id BIGINT NOT NULL,
    assigned_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY (batch_id, trainer_id),

    CONSTRAINT fk_batch_trainers_batch
        FOREIGN KEY (batch_id) REFERENCES batches(id),

    CONSTRAINT fk_batch_trainers_trainer
        FOREIGN KEY (trainer_id) REFERENCES trainers(id)
);

-- =========================================================
-- 13. SESSIONS
-- =========================================================

CREATE TABLE sessions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    batch_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    session_date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'SCHEDULED',

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_session_batch
        FOREIGN KEY (batch_id) REFERENCES batches(id)
);

-- =========================================================
-- 14. ATTENDANCE
-- =========================================================

CREATE TABLE attendance (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    session_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,
    status VARCHAR(20) NOT NULL,
    marked_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_attendance_session
        FOREIGN KEY (session_id) REFERENCES sessions(id),

    CONSTRAINT fk_attendance_student
        FOREIGN KEY (student_id) REFERENCES students(id),

    CONSTRAINT uq_attendance_student_session
        UNIQUE (session_id, student_id)
);

-- =========================================================
-- 15. ASSIGNMENTS
-- =========================================================

CREATE TABLE assignments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    course_id BIGINT NOT NULL,
    batch_id BIGINT NOT NULL,
    trainer_id BIGINT NOT NULL,
    difficulty VARCHAR(30),
    deadline DATETIME NOT NULL,
    maximum_marks DECIMAL(8,2) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    FOREIGN KEY (course_id) REFERENCES courses(id),
    FOREIGN KEY (batch_id) REFERENCES batches(id),
    FOREIGN KEY (trainer_id) REFERENCES trainers(id)
);

-- =========================================================
-- 16. ASSIGNMENT SUBMISSIONS
-- =========================================================

CREATE TABLE assignment_submissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    assignment_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,
    version INT NOT NULL,
    file_path VARCHAR(500),
    submitted_at DATETIME,
    status VARCHAR(30) NOT NULL DEFAULT 'SUBMITTED',

    FOREIGN KEY (assignment_id) REFERENCES assignments(id),
    FOREIGN KEY (student_id) REFERENCES students(id),

    UNIQUE (assignment_id, student_id, version)
);

-- =========================================================
-- 17. ASSIGNMENT EVALUATIONS
-- =========================================================

CREATE TABLE assignment_evaluations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    submission_id BIGINT NOT NULL UNIQUE,
    evaluator_id BIGINT NOT NULL,
    marks DECIMAL(8,2) NOT NULL,
    feedback TEXT,
    evaluated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (submission_id)
        REFERENCES assignment_submissions(id),

    FOREIGN KEY (evaluator_id)
        REFERENCES users(id)
);

-- =========================================================
-- 18. EXAMS
-- =========================================================

CREATE TABLE exams (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    course_id BIGINT NOT NULL,
    batch_id BIGINT NOT NULL,
    type VARCHAR(30) NOT NULL,
    duration_minutes INT NOT NULL,
    maximum_marks DECIMAL(8,2) NOT NULL,
    negative_marks DECIMAL(8,2) DEFAULT 0,
    passing_marks DECIMAL(8,2) NOT NULL,
    attempts_allowed INT NOT NULL DEFAULT 1,
    start_date_time DATETIME,
    end_date_time DATETIME,
    status VARCHAR(30) NOT NULL DEFAULT 'DRAFT',

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    FOREIGN KEY (course_id) REFERENCES courses(id),
    FOREIGN KEY (batch_id) REFERENCES batches(id)
);

-- =========================================================
-- 19. QUESTIONS
-- =========================================================

CREATE TABLE questions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    exam_id BIGINT NOT NULL,
    question_text TEXT NOT NULL,
    question_type VARCHAR(30) NOT NULL,
    marks DECIMAL(8,2) NOT NULL,
    negative_marks DECIMAL(8,2) DEFAULT 0,
    order_number INT NOT NULL,

    FOREIGN KEY (exam_id) REFERENCES exams(id),

    UNIQUE (exam_id, order_number)
);

-- =========================================================
-- 20. OPTIONS
-- =========================================================

CREATE TABLE options (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    question_id BIGINT NOT NULL,
    option_text TEXT NOT NULL,
    is_correct BOOLEAN NOT NULL DEFAULT FALSE,

    FOREIGN KEY (question_id) REFERENCES questions(id)
);

-- =========================================================
-- 21. EXAM ATTEMPTS
-- =========================================================

CREATE TABLE exam_attempts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    exam_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,
    attempt_number INT NOT NULL,
    started_at DATETIME NOT NULL,
    submitted_at DATETIME,
    status VARCHAR(30) NOT NULL DEFAULT 'IN_PROGRESS',
    score DECIMAL(8,2),

    FOREIGN KEY (exam_id) REFERENCES exams(id),
    FOREIGN KEY (student_id) REFERENCES students(id),

    UNIQUE (exam_id, student_id, attempt_number)
);

-- =========================================================
-- 22. ANSWERS
-- =========================================================

CREATE TABLE answers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    attempt_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    selected_option_id BIGINT,
    text_answer TEXT,
    coding_answer LONGTEXT,
    marks_awarded DECIMAL(8,2),

    FOREIGN KEY (attempt_id) REFERENCES exam_attempts(id),
    FOREIGN KEY (question_id) REFERENCES questions(id),
    FOREIGN KEY (selected_option_id) REFERENCES options(id),

    UNIQUE (attempt_id, question_id)
);

-- =========================================================
-- 23. EXAM RESULTS
-- =========================================================

CREATE TABLE exam_results (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    attempt_id BIGINT NOT NULL UNIQUE,
    student_id BIGINT NOT NULL,
    exam_id BIGINT NOT NULL,
    score DECIMAL(8,2) NOT NULL,
    maximum_marks DECIMAL(8,2) NOT NULL,
    passed BOOLEAN NOT NULL,
    result_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (attempt_id) REFERENCES exam_attempts(id),
    FOREIGN KEY (student_id) REFERENCES students(id),
    FOREIGN KEY (exam_id) REFERENCES exams(id)
);

-- =========================================================
-- 24. PROJECTS
-- =========================================================

CREATE TABLE projects (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    requirements TEXT,
    technology VARCHAR(255),
    batch_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    deadline DATETIME NOT NULL,
    maximum_marks DECIMAL(8,2) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    FOREIGN KEY (batch_id) REFERENCES batches(id),
    FOREIGN KEY (course_id) REFERENCES courses(id)
);

-- =========================================================
-- 25. PROJECT SUBMISSIONS
-- =========================================================

CREATE TABLE project_submissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    project_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,
    git_repository_url VARCHAR(500),
    submission_notes TEXT,
    submitted_at DATETIME,
    status VARCHAR(30) NOT NULL DEFAULT 'SUBMITTED',

    FOREIGN KEY (project_id) REFERENCES projects(id),
    FOREIGN KEY (student_id) REFERENCES students(id)
);

-- =========================================================
-- 26. PROJECT EVALUATIONS
-- =========================================================

CREATE TABLE project_evaluations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    submission_id BIGINT NOT NULL UNIQUE,
    evaluator_id BIGINT NOT NULL,

    architecture_marks DECIMAL(5,2),
    coding_standard_marks DECIMAL(5,2),
    database_design_marks DECIMAL(5,2),
    exception_handling_marks DECIMAL(5,2),
    security_marks DECIMAL(5,2),
    testing_marks DECIMAL(5,2),
    ui_ux_marks DECIMAL(5,2),
    documentation_marks DECIMAL(5,2),

    total_marks DECIMAL(6,2),
    feedback TEXT,
    evaluated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (submission_id)
        REFERENCES project_submissions(id),

    FOREIGN KEY (evaluator_id)
        REFERENCES users(id)
);

-- =========================================================
-- 27. FEE PLANS
-- =========================================================

CREATE TABLE fee_plans (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_id BIGINT NOT NULL,
    name VARCHAR(150) NOT NULL,
    total_amount DECIMAL(12,2) NOT NULL,
    number_of_installments INT NOT NULL DEFAULT 1,
    description TEXT,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    FOREIGN KEY (course_id) REFERENCES courses(id)
);

-- =========================================================
-- 28. PAYMENTS
-- =========================================================

CREATE TABLE payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    fee_plan_id BIGINT NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    payment_date DATETIME,
    payment_method VARCHAR(50),
    transaction_reference VARCHAR(255),
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    due_date DATE,
    receipt_path VARCHAR(500),

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    FOREIGN KEY (student_id) REFERENCES students(id),
    FOREIGN KEY (course_id) REFERENCES courses(id),
    FOREIGN KEY (fee_plan_id) REFERENCES fee_plans(id)
);

-- =========================================================
-- 29. CERTIFICATES
-- =========================================================

CREATE TABLE certificates (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    certificate_number VARCHAR(100) NOT NULL UNIQUE,
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    issue_date DATE NOT NULL,
    grade VARCHAR(10),
    status VARCHAR(30) NOT NULL DEFAULT 'ISSUED',

    FOREIGN KEY (student_id) REFERENCES students(id),
    FOREIGN KEY (course_id) REFERENCES courses(id)
);

-- =========================================================
-- 30. NOTIFICATIONS
-- =========================================================

CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    type VARCHAR(50) NOT NULL,
    title VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- =========================================================
-- 31. AUDIT LOGS
-- =========================================================

CREATE TABLE audit_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    action VARCHAR(100) NOT NULL,
    entity_type VARCHAR(100),
    entity_id BIGINT,
    description TEXT,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id) REFERENCES users(id)
);