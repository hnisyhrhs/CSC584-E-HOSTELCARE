-- Data test untuk table yang SUDAH ADA. Run sekali sahaja.
INSERT INTO DEPARTMENT (departID, departName) VALUES (1,'Electrical'),(2,'Plumbing'),(3,'Carpentry');
INSERT INTO COMPLAINTCATEGORY (catID, catName, defaultPriority, departID)
  VALUES (1,'Electrical','High',1),(2,'Plumbing','Medium',2),(3,'Furniture','Low',3),(4,'Door & Lock','Medium',3);
INSERT INTO TECHNICIAN (techID, techName, techEmail, techPassword, departID)
  VALUES (1,'Encik Razak','razak@test.com','password123',1),(2,'Encik Lim','lim@test.com','password123',2),(3,'Encik Samad','samad@test.com','password123',3);
INSERT INTO ADMIN (adminID, adminName, adminEmail, adminPassword) VALUES (1,'Admin','admin@test.com','password123');

-- Aduan contoh, guna student yang dah register
INSERT INTO COMPLAINT (complaintID, studID, catID, block, roomNumber, description, startTime, complaintStatus)
  SELECT 1001, MIN(studID), 3, 'Block A', 'A-101', 'Study chair leg is broken', CURRENT_TIMESTAMP, 'Pending' FROM STUDENT;
INSERT INTO COMPLAINT (complaintID, studID, catID, techID, adminID, block, roomNumber, description, startTime, endTime, complaintStatus)
  SELECT 1002, MIN(studID), 2, 2, 1, 'Block B', 'B-205', 'Bathroom tap is leaking', TIMESTAMP('2026-12-01 09:00:00'), TIMESTAMP('2026-12-02 07:00:00'), 'Resolved' FROM STUDENT;
