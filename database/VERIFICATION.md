# Database Verification

Database schema was executed on local MariaDB 10.4.32 using `database/database.sql`.

| Check | Result |
| --- | --- |
| Master records | 25 |
| Transactions | 30 |
| Tables | `users`, `evs`, `chargers`, `tariffs`, `charging_transactions` |
| Referential integrity | Invalid `user_id` insert rejected with MariaDB error 1452 |
| Recommendation seed | `CHG-002` Fast CCS2 had `IN_PROGRESS`; `CHG-001` Standard CCS2 was available at `2026-12-16 18:30:00` |
| Repeatability | Script was run twice and returned the same 25 master and 30 transaction counts |
| Submission copy | `02_Database/database.sql` SHA-256 matches `database/database.sql` |

Run from the project root:

```shell
mysql -u root --protocol=tcp --execute="SOURCE D:/NetBeansProjects/smartev/database/database.sql;"
```

The script recreates the local `smartev` schema. It is dummy data only.
