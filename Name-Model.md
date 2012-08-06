[Issue #193](https://github.com/daveyse/gedcomx/issues/193) has identified the need to provide multiple values for Names, Places, and Dates due to language/culture considerations. Also, there needs to be a method to track variations of a person's name. This page is intended as a spot to put use cases, requirements, and proposals for solving these needs, either as GEDCOM X specifications, or as extensions to GEDCOM X.

# Use Cases
1. 


# Requirements
The GEDCOM X name model must be able to...

1. keep original string representation alongside normalized model representation
2. itemize name parts by type: _PREFIX_, _GIVEN_, _SURNAME_ (or _FAMILY_NAME_), and _SUFFIX_
    1. Maintaining _order_ of the parts is less important than correctly identifying the parts
    2. It is **not** a requirement to be able to reconstruct the original name from name parts.
3. support names from diverse cultures, including a variety of scripts, name order, and punctuation
4. associate metadata for this name to assist with determining the name parts from the original string
    1. Due to algorithm complexities, correctly determining the name parts from the original string may take additional _context_ information.
    2. The process of parsing the original string into the correct parts is **not** included as part of the GEDCOM X specification.
    3. Some context may be able to be determined by the script used.
    4. _Culture_ and _geographic location_ are examples of typically desired metadata.

# Proposals
### 1. 

**PRO:** 

**CON:** 

**Comments:**

