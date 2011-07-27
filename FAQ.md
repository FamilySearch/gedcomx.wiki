**Is GEDCOM X backwards-compatible? Can GEDCOM X be read by consumers of legacy GEDCOM?**

No, a new parser is needed. But there is a lossless conversion from legacy GEDCOM to GEDCOM X. And there are
[[open source libraries|Code]] available for working with GEDCOM X to help ease the pain of migration.

**Does GEDCOM X define a file format so I can save my data on my computer and work with it using my favorite applications?**

[[Yep|File Format]]. And it's designed to address the major issues with legacy GEDCOM such as the lack of an evidence model, insufficient
support for the [[proof standard|https://wiki.familysearch.org/en/Genealogical_Proof_Standard]], and no way to enclose
multimedia files (e.g. images, audio, video, etc.).

See [[File Format]].

**How do I contribute? What if GEDCOM X is missing something?**

Have you seen the [[community documentation|Community]]?

**What licenses govern GEDCOM X?**

Code is opened under an [[Apache II|http://www.apache.org/licenses/LICENSE-2.0.html]] license. Other content is licensed under
a [[Creative Commons Attribution-ShareAlike 3.0 Unported License|http://creativecommons.org/licenses/by-sa/3.0/]].

**What's the governance model for GEDCOM X?**

The standard is currently being governed by [[FamilySearch|http://familysearch.org]], but it's really being driven by
[[the community|Community]]. The licenses are open and the process is transparent, and we readily
[[invite any feedback|https://github.com/FamilySearch/gedcomx/issues]] you may have about the governance model.

**What if FamilySearch drops the ball again and lets GEDCOM X go stagnant?**

It won't.

**But what if it does?**

Well, the licenses are open. I guess you could fork the project. But you couldn't use the name "GEDCOM", and you'd want
to seriously consider the danger of community fragmentation.

**What's up with the name "GEDCOM X"?**

Well...

* "GEDCOM X" denotes a clean break from the "legacy" GEDCOM standard and clearly communicates a new revision that is
   different from the old standard in scope and technology.
* "GEDCOM X" doesn't imply a project-level versioning scheme, making it convenient as an  "umbrella" name for profiles
   that can each be revisioned independently. (That's why we couldn't use "GEDCOM 7" or something.)
* The "X" is a loosely-coupled reference to "XML", which is a major technology being used to define the standard.
* The "X" has a generally accepted reference to the 'x' in "next", implying the "next" generation of a genealogical standard.
* The "X" has a precedent in the genealogical space, e.g. "Generation X".
* The "X" has a precedent in the technology space, being used quite successfully to denote a new version or platform or
   system, e.g. "Apple OS X", "Droid X", "X11", and all over the place by the W3C.
* The "X" is simple, brief, one-syllable, and easy to pronounce.

**Have you heard about BetterGEDCOM, OpenGen, ?**

Of course. We've heard about them and many others who are making efforts to standardize genealogical technologies. We applaud
the work of everybody willing to contribute to the standardization effort, and we hope they will continue to contribute
their voices.
