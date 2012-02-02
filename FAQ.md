**Is GEDCOM X backwards-compatible? Can GEDCOM X be read by consumers of legacy GEDCOM?**

No, a new parser is needed. But there is a lossless conversion from legacy GEDCOM to GEDCOM X. And there are
[[open source libraries|Code]] available for working with GEDCOM X to help ease the pain of migration.

**Does GEDCOM X define a file format so I can save my data on my computer and work with it using my favorite applications?**

[[Yep|File Format]]. And it's designed to address the major issues with legacy GEDCOM such as the lack of an evidence model, insufficient
support for the [[proof standard|https://wiki.familysearch.org/en/Genealogical_Proof_Standard]], and no way to enclose
multimedia files (e.g. images, audio, video, etc.).

See [[File Format]].

**How do I contribute? What if GEDCOM X is missing something?**

Have you checked out the [[community documentation|Community]]? Perhaps you could consider making a request for a
[[modeling recommendation|Modeling Recommendations]].

**What licenses govern GEDCOM X?**

Code is opened under an [[Apache II|http://www.apache.org/licenses/LICENSE-2.0.html]] license. Other content is licensed under
a [[Creative Commons Attribution-ShareAlike 3.0 Unported License|http://creativecommons.org/licenses/by-sa/3.0/]].

**What's the governance model for GEDCOM X?**

The project is being managed in an [open source](http://en.wikipedia.org/wiki/Open_source) manner with
requirements and contributions being provided by [[the community|Community]]. The licenses are open and the process is 
transparent, and [[feedback|https://github.com/FamilySearch/gedcomx/issues]] is readily invited. 
[FamilySearch](http://familysearch.org) is the current admin for the project.

**What if GEDCOM X goes stagnant like all the other standards efforts?**

It won't.

**But what if it does?**

Well, the licenses are open; you could fork the project. But you'd want to seriously consider the 
danger of community fragmentation.

**What's up with the name "GEDCOM X"?**

Well...

* "GEDCOM X" denotes a clean break from the "legacy" GEDCOM standard and clearly communicates a new revision that is
   different from the old standard in scope and technology.
* "GEDCOM X" doesn't imply a project-level versioning scheme, making it convenient as an  "umbrella" name for sections
   of the standard that can each be revisioned independently.
* The "X" is a loosely-coupled reference to "XML", which is a major technology being used to define the standard.
* The "X" has a generally accepted reference to the 'x' in "next", implying the "next" generation of a genealogical standard.
* The "X" has a precedent in the genealogical space, e.g. "Generation X".
* The "X" has a precedent in the technology space, being used quite successfully to denote a new version or platform or
   system, e.g. "Apple OS X", "Droid X", "X11", and all over the place by the W3C.
* The "X" is simple, brief, one-syllable, and easy to pronounce.

**Have you heard about FHISO (BetterGEDCOM), OpenGen, ?**

Of course. We've heard about them and many others who are making efforts to standardize genealogical technologies. We applaud
the work of everybody willing to contribute to the standardization effort, and we hope they will continue to contribute
their voices.

**What is the difference between a _source_ and a _record_ in the GEDCOM X model?**

A _source_ is a generic term that is used to refer to the source of genealogical information. There are many different
things from which genealogical information can be derived. These include _physical artifacts_ like books, grave stones, and
census records as well as _digital artifacts_ like digital images. The notion of a "source" is always relative to
what is citing it as a source. For example, an online image isn't considered a "source" except from the perspective of the
data that cites it as such.

You'll soon notice that there is no object named "source" in the GEDCOM X model because a source can take the
form of many different things. To refer to a source that doesn't carry its own metadata--such as a physical
artifact or an image on a third-party website--a _description_ of the source can be created using common metadata standards
like [Dublin Core](http://dublincore.org/).

A `record` in the GEDCOM X model is a special type of _digital artifact_ that describes the contents of another artifact. A
record is the result of _extraction_. One of the primary purposes of the `record` is to be referenced as a source of genealogical
data, so part of its definition is the metadata needed to cite it as a source. Like other artifacts, a `record` doesn't become
a source until it is cited as such.

**Why does GEDCOM X define two separate models for _record_ data and _conclusion_ data?**

See [[Conclusion-Record Distinction|Conclusion Record Distinction]].
