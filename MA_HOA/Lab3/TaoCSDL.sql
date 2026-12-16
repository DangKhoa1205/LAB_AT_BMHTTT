
IF DB_ID(N'LAB3_MaHoaKhoaCongKhai') IS NULL
BEGIN
    CREATE DATABASE LAB3_MaHoaKhoaCongKhai;
END;
GO

USE LAB3_MaHoaKhoaCongKhai;
GO

IF OBJECT_ID(N'dbo.History', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.History
    (
        Id BIGINT IDENTITY(1,1) PRIMARY KEY,
        Algorithm NVARCHAR(30) NOT NULL,
        Operation NVARCHAR(12) NOT NULL
            CHECK (Operation IN ('ENCRYPT', 'DECRYPT', 'SIGN', 'VERIFY')),
        InputLength INT NOT NULL,
        Success BIT NOT NULL,
        CreatedAt DATETIME2 NOT NULL DEFAULT SYSDATETIME()
    );
END;
GO


USE LAB3_MaHoaKhoaCongKhai;
GO
SELECT * FROM dbo.History;
