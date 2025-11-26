-- Prefix passwords with {noop} so DelegatingPasswordEncoder treats them as NoOp and avoids BCrypt warnings
INSERT INTO users (name, email, username, password) VALUES
('John Doe', 'john.doe@example.com','johndoe','{noop}pass1'),
('Jane Smith', 'jane.smith@example.com','janesmith', '{noop}pass2'),
('Bob Johnson', 'bob.johnson@example.com', 'bobjohn' , '{noop}pass3');