# Assumptions

Each entry: what was unclear, what I assumed, and why.

1. **Which language to build in.** The repo holds five starters. I built only the Java one (`java/`) and left the other four untouched, because the brief asks for one solution.
2. **Where interest rules live.** The brief says results must be preserved and the design extensible. I assumed the existing `TimeDepositCalculator` stays unchanged and is called as is by the service. Reworking its if-chain risks changing balances, and the brief asks for proof that they did not change.
3. **What "update balances" does per call.** I assumed one call applies one month of interest, as the calculator does, and that a deposit is credited at most once per calendar month. The service skips a deposit when its last interest date falls in the same or a later month than the requested date, so repeating the call, or sending an earlier date, credits nothing more. A deposit never credited has no last interest date and is always eligible. The brief does not ask for this guard, but it says each call adds one month of interest, so I treated a repeat call in the same month as a mistake to protect against. The rule is `TimeDeposit.canApplyInterest`.
4. **Date parameter and response.** `PUT /time-deposits/balances` takes an optional `date` (yyyy-MM-dd) and defaults to today. The brief leaves the format open, so I used ISO dates. The brief also gives no status code or body for this endpoint, so I chose to reply `200` with `{"updated": n}`, where `n` is the number of deposits credited by the call, instead of an empty `204 No Content`. The count lets a caller see that a repeat call credited nothing. A date later than today is rejected with `400`.
5. **Withdrawals and interest.** `TimeDeposit` has no withdrawals field, and the brief does not say withdrawals reduce the interest base. I assumed they do not: they are returned by `GET /time-deposits` for display only, and the calculator ignores them.
6. **Withdrawal creation.** The brief allows exactly two endpoints, so there is no way to create withdrawals through the API. They come from seed data.
7. **Seed data and ids.** Ids are plain integers with no generator, so I assumed the tables are filled by a Flyway migration with sample rows (three deposits, one withdrawal) rather than by the API.
8. **Money types.** The calculator uses `Double`, the database uses `NUMERIC(19, 2)`. I assumed the conversion at the persistence boundary is acceptable and kept the calculator's floating-point behaviour, since changing it could change results.
9. **Column names.** The brief names columns in camelCase (`planType`, `openedDate`). I kept those names exactly in the schema instead of snake_case.
10. **Single currency.** As the brief states, no currency field or conversion exists.
11. **Invalid input.** The brief says it is not required, so unknown plan types, bad dates and similar cases are not handled. An unknown plan type earns no interest, which is what the calculator does today.
12. **Running the app.** I assumed Docker Compose is an acceptable way to start Postgres and the app together, and that Testcontainers runs the integration tests against a real Postgres.
