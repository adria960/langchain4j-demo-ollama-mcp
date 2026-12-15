INSERT INTO `orders`
    (`order_id`, `customerName`, `productName`, `status`, `paymentStatus`, `currentLocation`, `expectedDelivery`, `totalAmount`)
VALUES
 ('ORD-101', 'Amra Kovačević', 'MacBook Pro 16', 'SHIPPED', 'PAID', 'Sarajevo Hub', '2026-12-12', 4850.00),
 ('ORD-102', 'Emir Hadžić', 'Dell UltraSharp 27 Monitor', 'PROCESSING', 'PAID', 'Skladište Tuzla', '2026-12-15', 890.50),
 ('ORD-103', 'Selma Begić', 'Logitech MX Master 3S', 'DELIVERED', 'PAID', 'Mostar', '2026-12-08', 210.00),
 ('ORD-104', 'Tarik Babić', 'acKeychron Q1 Pro Tastatura', 'ON_HOLD', 'PENDING', 'Carina Sarajevo', '2026-12-18', 340.00);


INSERT INTO `orders` (`order_id`, `customerName`, `productName`, `status`, `paymentStatus`, `currentLocation`, `expectedDelivery`, `totalAmount`) VALUES
 ('ORD-1001', 'Rahul Sharma', 'MacBook Pro 14', 'SHIPPED', 'PAID', 'Bengaluru Distribution Center', '2026-10-05', 189999.00),
 ('ORD-1002', 'Priya Verma', 'Sony WH-1000XM6', 'DELIVERED', 'PAID', 'Pune', '2026-09-29', 34990.00),
  ('ORD-1003', 'Amit Kumar', 'Samsung Galaxy S26', 'PROCESSING', 'PAID', 'Mumbai Warehouse', '2026-10-07', 82999.00),
  ('ORD-1004', 'Sneha Reddy', 'Apple Watch Series 12', 'SHIPPED', 'PAID', 'Hyderabad Hub', '2026-10-04', 45900.00),
 ('ORD-1005', 'Vikas Singh', 'Dell XPS 14', 'DELAYED', 'PAID', 'Delhi Distribution Center', '2026-10-08', 149999.00),
  ('ORD-1006', 'Anjali Mehta', 'iPad Air', 'CANCELLED', 'REFUNDED', 'Chennai Warehouse', NULL, 69900.00),
  ('ORD-1007', 'Rohit Das', 'Logitech MX Master 4', 'DELIVERED', 'PAID', 'Kolkata', '2026-09-28', 11999.00),
   ('ORD-1008', 'Neha Patil', 'Samsung 55 Inch OLED TV', 'SHIPPED', 'PAID', 'Nagpur Logistics Hub', '2026-10-06', 129999.00),
    ('ORD-1009', 'Arjun Nair', 'PlayStation 5 Pro', 'PROCESSING', 'PAID', 'Kochi Warehouse', '2026-10-07', 74999.00),
    ('ORD-1010', 'Kavya Rao', 'AirPods Pro', 'DELAYED', 'PAID', 'Bengaluru Distribution Center', '2026-10-07', 24900.00);
