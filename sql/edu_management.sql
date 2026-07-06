CREATE TABLE edu_college (
  college_id BIGINT PRIMARY KEY,
  college_code VARCHAR(30) NOT NULL UNIQUE,
  college_name VARCHAR(80) NOT NULL,
  short_name VARCHAR(50),
  leader VARCHAR(30),
  phone VARCHAR(30),
  address VARCHAR(100),
  status CHAR(1) DEFAULT '0',
  create_time DATETIME,
  update_time DATETIME,
  remark VARCHAR(255)
);

CREATE TABLE edu_major (
  major_id BIGINT PRIMARY KEY,
  major_code VARCHAR(30) NOT NULL UNIQUE,
  major_name VARCHAR(80) NOT NULL,
  college_id BIGINT NOT NULL,
  manager VARCHAR(30),
  education_level VARCHAR(20),
  length_of_schooling INT,
  status CHAR(1) DEFAULT '0',
  create_time DATETIME,
  update_time DATETIME,
  remark VARCHAR(255)
);

CREATE TABLE edu_teacher (
  teacher_id BIGINT PRIMARY KEY,
  teacher_code VARCHAR(30) NOT NULL UNIQUE,
  teacher_name VARCHAR(50) NOT NULL,
  college_id BIGINT NOT NULL,
  gender CHAR(1),
  title VARCHAR(30),
  phone VARCHAR(30),
  status CHAR(1) DEFAULT '0',
  create_time DATETIME,
  update_time DATETIME,
  remark VARCHAR(255)
);

CREATE TABLE edu_class (
  class_id BIGINT PRIMARY KEY,
  class_code VARCHAR(30) NOT NULL UNIQUE,
  class_name VARCHAR(80) NOT NULL,
  major_id BIGINT NOT NULL,
  head_teacher_id BIGINT,
  grade VARCHAR(20),
  entrance_year INT,
  status CHAR(1) DEFAULT '0',
  create_time DATETIME,
  update_time DATETIME,
  remark VARCHAR(255)
);

CREATE TABLE edu_student (
  student_id BIGINT PRIMARY KEY,
  student_code VARCHAR(30) NOT NULL UNIQUE,
  student_name VARCHAR(50) NOT NULL,
  class_id BIGINT NOT NULL,
  gender CHAR(1),
  phone VARCHAR(30),
  address VARCHAR(100),
  status CHAR(1) DEFAULT '0',
  create_time DATETIME,
  update_time DATETIME,
  remark VARCHAR(255)
);
