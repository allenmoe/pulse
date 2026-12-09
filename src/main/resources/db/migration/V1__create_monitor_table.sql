CREATE TABLE monitor (
     id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
     name varchar(100) NOT NULL,
     type varchar(10) NOT NULL
           CHECK (type IN ('TCP', 'HTTP', 'KEYWORD')),
     url varchar (2048),
     host varchar(255),
     port integer
           CHECK (port BETWEEN 1 AND 65535),
     expected_status integer,
     keyword varchar(255),
     interval_seconds integer NOT NULL DEFAULT 60
           CHECK (interval_seconds >= 10),
     timeout_ms integer NOT NULL DEFAULT 5000,
     slow_threshold_ms integer NOT NULL DEFAULT 2000,
     failure_threshold integer NOT NULL DEFAULT 3,
     recovery_threshold integer NOT NULL DEFAULT 2,
     state varchar(10) NOT NULL DEFAULT 'UNKNOWN'
           CHECK (state IN ('UNKNOWN', 'UP', 'DOWN', 'PAUSED')),
     consecutive_failures integer NOT NULL DEFAULT 0,
     consecutive_successes integer NOT NULL DEFAULT 0,
     show_on_status_page boolean NOT NULL DEFAULT FALSE,
     next_check_at timestamptz,
     created_at timestamptz NOT NULL DEFAULT now(),
     updated_at timestamptz NOT NULL DEFAULT now()
);
