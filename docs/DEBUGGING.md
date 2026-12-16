# Debugging Summary

## Nested categories unsaved

- **Bug:** `save()` wrote only the top-level categories. So Food/Groceries and its limits were left out.
- **Found:** during evaluation, bottom-level categories were left out.
- **Fix:** `saveCategories` now calls itself on each subcategory.

## `record()` returned too early

- **Bug:** a "return success;" inside the Expense branch ended the method before the expense was added to the transaction list or its category.
- **Found:** during testing.
- **Fix:** return early only when the withdrawal fails (`return false;`).
