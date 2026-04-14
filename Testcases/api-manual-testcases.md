# Prompt to Copilot

You are a senior QA engineer with expertise in API testing.

Analyze the InvenTree Parts API schema and generate comprehensive manual API test cases.

Reference:
- Parts API: https://docs.inventree.org/en/stable/api/schema/part/

Scope:
Generate test cases covering the following:

1. CRUD Operations
- Create Part (POST /api/part/)
- Get Part List (GET /api/part/)
- Get Part by ID (GET /api/part/{id})
- Update Part (PUT/PATCH /api/part/{id})
- Delete Part (DELETE /api/part/{id})

2. Part Categories APIs
- Create, update, delete categories
- Assign part to category

3. Filtering, Search, Pagination
- Filter by category
- Search by name/IPN
- Pagination using limit/offset

4. Field-Level Validation
- Required fields validation
- Max length constraints
- Null/empty values
- Invalid data types
- Read-only fields

5. Relational Integrity
- Valid/invalid category assignment
- Supplier linkage
- Default location constraints

6. Edge Cases & Negative Scenarios
- Duplicate IPN
- Invalid payloads
- Unauthorized access (401)
- Forbidden actions (403)
- Conflict scenarios (409)
- Non-existent resource (404)

7. Boundary Testing
- Max field lengths
- Special characters
- Empty strings

Output Format (strict):

| Test Case ID | Title | Endpoint | Method | Preconditions | Steps | Expected Result | Priority |

Guidelines:
- Include positive, negative, and boundary test cases
- Ensure business logic validation (not just status codes)
- Keep steps clear and concise
- Ensure API response validation (status + data correctness)

Generate at least 15–20 high-quality test cases.


# API Manual Test Cases – InvenTree Parts Module

| TC_ID | Title | Endpoint | Method | Preconditions | Steps | Expected Result | Priority |
|------|------|----------|--------|--------------|------|----------------|---------|

| TC_API_001 | Create part with valid data | /api/part/ | POST | Authenticated user | Send valid payload with name, category, IPN | 201 Created, part returned with ID | High |

| TC_API_002 | Create part with missing required field (name) | /api/part/ | POST | Authenticated user | Send payload without name | 400 Bad Request with validation error | High |

| TC_API_003 | Create part with IPN exceeding max length | /api/part/ | POST | Authenticated user | Send IPN > 100 chars | Validation error (max length exceeded) | Medium |

| TC_API_004 | Create part with invalid data type | /api/part/ | POST | Authenticated user | Send string instead of integer for category | 400 Bad Request | High |

| TC_API_005 | Get all parts list | /api/part/ | GET | Authenticated user | Send GET request | 200 OK with list of parts, includes count & results | High |

| TC_API_006 | Validate pagination | /api/part/?limit=10&offset=0 | GET | Parts exist | Send request with limit & offset | Response contains limited results and pagination fields | Medium |

| TC_API_007 | Filter parts by category | /api/part/?category=1 | GET | Category exists | Send request with category filter | Only parts from that category returned | Medium |

| TC_API_008 | Search parts using keyword | /api/part/?search=test | GET | Parts exist | Search using keyword | Relevant parts returned (based on name/IPN etc.) | Medium |

| TC_API_009 | Get part by valid ID | /api/part/{id} | GET | Part exists | Fetch part by ID | 200 OK with correct part details | High |

| TC_API_010 | Get part by invalid ID | /api/part/{id} | GET | Invalid ID | Send request | 404 Not Found | High |

| TC_API_011 | Update part with valid data | /api/part/{id} | PATCH | Part exists | Update name or description | 200 OK, data updated successfully | High |

| TC_API_012 | Update read-only field | /api/part/{id} | PATCH | Part exists | Try updating read-only field (e.g., pk, creation_date) | Field ignored or error returned | High |

| TC_API_013 | Delete part | /api/part/{id} | DELETE | Part exists | Send delete request | 204 No Content | High |

| TC_API_014 | Unauthorized access | /api/part/ | GET | No auth token | Send request | 401 Unauthorized | High |

| TC_API_015 | Create part with negative default_expiry | /api/part/ | POST | Authenticated user | Send default_expiry < 0 | Validation error (minimum constraint violated) | Medium |