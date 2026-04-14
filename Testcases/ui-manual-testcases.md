# Prompt to Copilot

You are a senior QA engineer.

Generate comprehensive manual UI test cases for the InvenTree Parts module.

Cover:
- Part creation (manual + import)
- Part detail page (Stock, BOM, Allocated, Build Orders, Parameters, Variants, Revisions, Attachments, Related Parts, Test Templates)
- Part categories (hierarchy, filtering)
- Part attributes (Virtual, Template, Assembly, Component, Trackable, Purchaseable, Salable, Active/Inactive)
- Units of measure
- Part revisions

Include:
- Positive
- Negative
- Boundary cases

# Manual UI Test Cases for InvenTree Parts Module

| Test Case ID | Title                                      | Preconditions                                                                 | Steps                                                                                       | Expected Result                                                                 | Priority |
|--------------|--------------------------------------------|-------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------|----------|
| TC-001       | Create a new part manually                | User is logged in; has access to the Parts module                            | 1. Navigate to Parts module. <br> 2. Click "Create Part". <br> 3. Fill in details. <br> 4. Save. | Part is created successfully and visible in the parts list.                     | High     |
| TC-002       | Import parts from a file                  | User is logged in; has a valid import file                                   | 1. Navigate to Parts module. <br> 2. Click "Import". <br> 3. Upload file. <br> 4. Confirm. | Parts are imported successfully and visible in the parts list.                 | High     |
| TC-003       | View part details                         | At least one part exists                                                     | 1. Navigate to Parts module. <br> 2. Select a part. <br> 3. View details.                 | Part details are displayed correctly.                                           | Medium   |
| TC-004       | Add stock to a part                       | At least one part exists                                                     | 1. Open part details. <br> 2. Navigate to "Stock" tab. <br> 3. Add stock.                 | Stock is added successfully and reflected in the stock tab.                     | High     |
| TC-005       | Create a BOM for a part                   | At least one part exists                                                     | 1. Open part details. <br> 2. Navigate to "BOM" tab. <br> 3. Add BOM items.               | BOM is created successfully and visible in the BOM tab.                         | High     |
| TC-006       | Assign a parameter to a part              | At least one part exists                                                     | 1. Open part details. <br> 2. Navigate to "Parameters" tab. <br> 3. Add a parameter.      | Parameter is added successfully and visible in the parameters tab.              | Medium   |
| TC-007       | Create a part category                    | User is logged in                                                            | 1. Navigate to Categories. <br> 2. Click "Create Category". <br> 3. Fill in details. <br> 4. Save. | Category is created successfully and visible in the categories list.           | Medium   |
| TC-008       | Filter parts by category                  | At least one category and parts exist                                        | 1. Navigate to Parts module. <br> 2. Apply category filter.                              | Parts are filtered correctly based on the selected category.                    | Medium   |
| TC-009       | Mark a part as inactive                   | At least one part exists                                                     | 1. Open part details. <br> 2. Edit part. <br> 3. Mark as inactive. <br> 4. Save.         | Part is marked as inactive and no longer appears in active parts list.         | Low      |
| TC-010       | Create a part revision                    | At least one part exists                                                     | 1. Open part details. <br> 2. Navigate to "Revisions" tab. <br> 3. Add a revision.       | Revision is created successfully and visible in the revisions tab.             | Medium   |
| TC-011       | Add an attachment to a part               | At least one part exists                                                     | 1. Open part details. <br> 2. Navigate to "Attachments" tab. <br> 3. Upload a file.      | Attachment is added successfully and visible in the attachments tab.            | Low      |
| TC-012       | Search for a part                        | At least one part exists                                                     | 1. Navigate to Parts module. <br> 2. Use the search bar. <br> 3. Enter part name.         | Relevant parts are displayed based on the search query.                         | High     |
| TC-013       | Validate part creation with missing fields | User is logged in                                                            | 1. Navigate to Parts module. <br> 2. Click "Create Part". <br> 3. Leave mandatory fields empty. <br> 4. Save. | Error message is displayed for missing mandatory fields.                        | High     |
| TC-014       | Delete a part                             | At least one part exists                                                     | 1. Open part details. <br> 2. Click "Delete". <br> 3. Confirm deletion.                  | Part is deleted successfully and no longer visible in the parts list.           | High     |
| TC-015       | Verify part attributes                    | At least one part exists with attributes                                     | 1. Open part details. <br> 2. Navigate to "Attributes" tab.                              | Attributes are displayed correctly and match the part configuration.            | Medium   |
