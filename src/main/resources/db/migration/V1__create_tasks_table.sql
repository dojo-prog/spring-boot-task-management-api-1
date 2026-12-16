CREATE TABLE tasks (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    
    title VARCHAR(150) NOT NULL, 
    description TEXT,

    priority VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,

    due_date DATE, 
    
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(), 
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),

    CONSTRAINT chk_task_priority 
        CHECK (priority IN ('LOW', 'MEDIUM', 'HIGH', 'URGENT')), 

    CONSTRAINT chk_task_status
        CHECK (status IN ('PENDING', 'IN_PROGRESS', 'COMPLETED'))
);