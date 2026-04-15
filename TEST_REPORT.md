# Test Report

Date: 2026-04-15

Project: `response-lab`
Test class: `ua.chnu.response.service.ItemResponseServiceTest`

Result:
- Tests run: 7
- Failures: 0
- Errors: 0
- Skipped: 0
- Status: BUILD SUCCESS

Mandatory 5 cases from lecture:
1. `getById` -> item exists -> success response
2. `getById` -> item missing -> 404 + `Item not found`
3. `getAll` -> list not empty -> success response
4. `getAll` -> list empty -> 404 + `List is empty`
5. `update` -> item exists -> updated item in response

Extra tests (for additional points):
6. `update` -> item missing -> 404 + `Item not found for update`
7. successful response should not contain `errorMessage`
