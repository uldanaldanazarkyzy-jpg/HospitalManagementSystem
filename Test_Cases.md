# Test Cases

The following tests describe expected behavior. Run them through the menu or by creating test objects in code. Record the actual result observed during your own execution before submission.

| # | Input / action | Expected result | Actual result |
|---|---|---|---|
| 1 | Create Patient and Doctor objects | IDs are unique across both subclasses | To be completed |
| 2 | Construct with blank name, age 130, negative salary | Safe defaults: Unknown, 0, salary 0 | To be completed |
| 3 | Set invalid name or age | Setter returns false; old value remains | To be completed |
| 4 | Charge 2000 to balance 5000 | Balance becomes 7000 | To be completed |
| 5 | Pay 3000 from balance 7000 | Balance becomes 4000 | To be completed |
| 6 | Pay 5000 from balance 4000 | Rejected; balance remains 4000 | To be completed |
| 7 | Charge/pay zero, negative, NaN or infinity | Rejected; balance unchanged | To be completed |
| 8 | Update a doctor's specialization | Appointment shows updated specialization | To be completed |
| 9 | Display department and appointment | Correct referenced objects and owned details shown | To be completed |
| 10 | Search for unknown ID | Error message; menu continues | To be completed |
| 11 | Enter invalid menu input | Error message; menu continues | To be completed |
| 12 | Select 0 | Application terminates normally | To be completed |

**Important:** Replace each “To be completed” entry with the actual result from your own test run. Do not claim a test passed until you have run it.
