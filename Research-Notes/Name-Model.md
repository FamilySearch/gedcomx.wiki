## Notice

This document is considered as a research note and does not necessarily reflect current thinking and decisions. It was preserved
for historical purposes.

# Name Model

[Issue #193](https://github.com/daveyse/gedcomx/issues/193) has identified (among other things) the need to provide multiple values for names due to
language/culture considerations. Also, there needs to be a method to track variations of a person's name. This page is intended as a spot to put
use cases, requirements, and proposals for solving these needs, either as GEDCOM X specifications, or as extensions to GEDCOM X.

# Use Cases

1. A user enters the name of his paternal grandmother: "Mrs. Elizabeth Jane Munrow Simons, Duchess of Kent", with
  1. Prefix: Mrs.
  2. Given: Elizabeth Jane Munrow (Munrow was her maiden name)
  3. Surname: Simons
  4. Suffix: Duchess of Kent
2. A user extracts the name of an ancestor from a census record: "Hyde-Smith, Jason H."
3. A user records the name of his mother from Korea: in Hangul "채수정", and romanized: "Chae Su-Jeong" (order is surname-first).
4. A user has traced his line back to the famous Kazakh poet "Буха́р жыра́у Калкама́нулы" and in Persian "قالقامانۇلى، بۇقار جىرا", and knows that his given name is "Bukhar-zhirau" (translated as "Bard from Bukhara [Uzbekistan]"), and his surname is "Kalmakanov", born in 1693.
5. A user finds a record from France with only a given name: "Jean", born in 1829, apparently a foster child or sibling to his great grandfather.
6. An application needs to be able to identify the cultural context of a name form to be able to:
  1. select the correct form of the name to display to a user
  2. correctly display the name form according to the cultural context of the _user_.

# Requirements

The GEDCOM X name model must be able to...

1. Maintain the original text representation alongside alternate forms of the name representation.
2. itemize name parts by type: _PREFIX_, _GIVEN_, _SURNAME_ (or _FAMILY_NAME_), and _SUFFIX_
  1. Maintaining _order_ of the parts is less important than correctly identifying the parts
  2. It is **not** a requirement to be able to reconstruct the original name from name parts.
3. support names from diverse cultures, including a variety of scripts, name order, and punctuation.
4. identify the cultural context for each name form
  1. Due to algorithm complexities, correctly determining the name parts from the original string may take additional _context_ information.
  2. The process of parsing the original string into the correct parts is **not** included as part of the GEDCOM X specification.
  3. Some context may be able to be determined by the script used.
  4. _Culture_ and _geographic location_ are examples of typically desired metadata.

# Anticipated Model Changes

The GEDCOM X `NameForm` needs to adopt an additional property to identify the cultural context. The value of this property _should_ be a local
identifier that conforms to [BCP 47](http://tools.ietf.org/html/bcp47).