
USE master;
GO

-- Tạo tài khoản đăng nhập SQL Server
IF NOT EXISTS (
    SELECT 1 FROM sys.sql_logins
    WHERE name = N'lab3_user'
)
BEGIN
    CREATE LOGIN lab3_user
    WITH PASSWORD = 'LabUser@2026',
         CHECK_POLICY = OFF;
END;
GO

-- Chuyển sang database LAB 3
USE LAB3_MaHoaKhoaCongKhai;
GO

-- Tạo user trong database
IF NOT EXISTS (
    SELECT 1 FROM sys.database_principals
    WHERE name = N'lab3_user'
)
BEGIN
    CREATE USER lab3_user FOR LOGIN lab3_user;
END;
GO

-- Cấp quyền đọc và thêm lịch sử
GRANT SELECT, INSERT ON dbo.History TO lab3_user;
GO
