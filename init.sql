-- This script is executed when the PostgreSQL container starts for the first time
-- It can be used to create additional databases or users if needed

-- Example: Create additional database (commented out)
-- CREATE DATABASE testdb;

-- Example: Create additional user (commented out)
-- CREATE USER testuser WITH ENCRYPTED PASSWORD 'testpassword';
-- GRANT ALL PRIVILEGES ON DATABASE testdb TO testuser;

-- Print startup message
SELECT 'PostgreSQL container is ready for Spring Boot application!' AS message;