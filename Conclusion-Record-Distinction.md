## Whence the Record Model?

Since all we’re talking about is genealogy, why not have one “genealogy model”?  Both models need to hold the same type of information; why can’t they be the same objects?  Looking at the surface, these models have a lot of common terms.  There are Relationships, Names, Facts, Dates, Places, Genders, etc. in both models.  Additionally, the structures of these two models appear to be almost identical.  For example, in both models, a Person(a) has Names, Facts, and Gender;  a Relationship has Facts and references two Person(a)s; and a Fact has a Date and Place.  These are the same domain, no?

We don't think so. Common terms do not equate to common domain. Name, Account, Dollar Amount, Tax, and Transaction Date are also common terms in accounting systems, but that doesn’t necessarily mean Accounts Payable, Account Receivable, and Payroll systems should share the same schema. 

The Record and Conclusion Models are, semantically, trying to accomplish very different things. The Conclusion Model is trying to justify the conclusion that a person existed with associated information and specific relationships to other persons. The Record Model is documenting the existence of a record concerning some persona.

If we define the domain as “genealogy” instead of “genealogical conclusions” and “genealogical evidence”, then we could try to put all these terms into one all-purpose, generic “genealogy model” to handle the wide breadth of use cases and processes within the industry.  Combining these domains would make for a smaller, more generic model which would confuse the “person existed” assertion with the “record existence” documentation.  This would also increase implementation complexity.  Additional code must be written across multiple systems to differentiate between objects used for transcriptions and objects used for conclusions.  These objects have very different requirements.  In the context of software design principles, merging these objects would violate the “single responsibility principle” and “interface segregation principle” within [SOLID object-oriented design](http://en.wikipedia.org/wiki/Solid_%28object-oriented_design%29).

Here’s a list of some of the dichotomies between the two models:

Record Model|Conclusion Model
------------|----------------
Evidence-based|Conclusion-based
Generally, a snapshot in time|Across time
Static, with minimal re-edits|Dynamic, with many re-edits
Field-based (It's a transcription with "original" value, "interpreted" value, and a "label")|(nothing equivalent)
Record object|(nothing equivalent)
Fundamental Unit: Record|Fundamental Unit: Person
Age|(nothing equivalent)
Self-contained records|Interdependent entities
Record facts (e.g. film/image number, page number, etc.)|(nothing equivalent)
(nothing equivalent)|Alternate Name Forms
"Primary" facts and "principal" personas|(nothing equivalent)
Date, Place, Age parts to accommodate specific fields on the source image|(nothing equivalent)
Target audience: large-scale, field-based record data providers|Target audience: conclusion-based genealogical research managers
Goal: Processes are more tailored to fast data-entry use cases.  It is more valuable for users to key breadth over depth.  That is, we’re more interested in data-entry users keying more records with fewer, high-quality fields such as name, date, and place; instead of keying fewer records that go deeper into lower-value fields.  Entering how confident a user is in their transcription of each field, what they concluded, why they concluded it, etc. will give us deeper records, but significantly fewer of them.   We’re more interested in helping people find the evidence image, not rationalizing the existence of the evidence data.|Processes are targeted to accurately capturing research and conclusions with high attribution, citation, and confidence support.  Highly genealogically-sound processes are intended to be supported.

For more context and additional details, see [this whitepaper](twomodels-whitepaper.pdf).


