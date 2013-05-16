<div><a href="Genealogical%20Research%20Process.pdf" style="margin-bottom:180px"><img src="Genealogical%20Research%20Process.png" width="800" alt="Genealogical Research Process" /></a></div>

---

###Essential Data Concepts from the Genealogical Research Process

The GEDCOM X project identifies the following as essential data concepts from the genealogical research process:
 
<div><img src="Genealogical%20Research%20Process%20-%20Domain%20Model.png" width="799" alt="Genealogical Research Process - Data Domain" /></div>

* __*Source*__ &mdash; a container of _Information_<sup><a name="footnoteref1"/><a href="#footnote1">1</a></sup>
* __*Information*__ &mdash; statements based on experience, fabrication, hearsay, intuition, observation, reading, research, or some other means; a _Source_’s surface content, including its physical characteristics; what we see or hear when we examine a source, not what we interpret<sup><a name="footnoteref2"/><a href="#footnote2">2</a></sup>
* __*Question*__ &mdash; a question that research aims to answer; in genealogy, a focused question that seeks unknown _Information_ about a documented person and that helps frame research scope, lead to relevant _Information_, and identify _Evidence_<sup><a name="footnoteref3"/><a href="#footnote3">3</a></sup>
* __*Evidence*__ &mdash; _Information_ used to answer a research _Question_
* __*Analysis*__ &mdash; refers to two processes: _(a)_ recognizing the _Information_ items a _Source_ contains that are likely to answer a research question; _(b)_ considering the characteristics, purpose, and history of a _Source_ and its relevant _Information_ items in order to determine their likely accuracy<sup><a name="footnoteref4"/><a href="#footnote4">4</a></sup>
* __*Hypothesis*__ &mdash; a potential _Answer_ to a research _Question_
* __*Conclusion*__ &mdash; an accepted _Answer_ to a research _Question_
* __*Proof*__ &mdash; a _Conclusion_ **explained**

###Modeling Data Concepts from the Genealogical Research Process in GEDCOM X

####_Questions_
At this time, the core GEDCOM X model does not include a provision for modeling _Questions_ (research goals), but it might be a good candidate for a future [[extension|Extensions]].)

####_Answers_
Use specializations of [`Subject`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#subject) to record _Answers_ to research _Questions_.

####_Information_
Use specializations of [`Subject`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#subject) to record _Information_ found in a single _Source_.  Configure the [`Subject`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#subject) to adhere to the [Extracted Conclusion Constraints](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#extracted-conclusion-constraints).

####_Evidence_
Use an [`EvidenceReference`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#evidence-reference) to association a [`Subject`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#subject) containing an _Answer_ with a [`Subject`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#subject) containing _Information_.

####_Source_
Use a [`SourceDescription`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#source-description) to describe a _Source_, then reference that description in the data entities in the [`Subject`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#subject) representing the _Information_ from that _Source_ by adding instances of [`SourceReference`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#source-reference) as appropriate.

####_Analysis_ and _Proof_
Use a [`Document`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#document) of type `http://gedcomx.org/Analysis` to record analysis and/or proof arguments.  To support more complex narrative layout needs (e.g., footnotes, tables, images, etc.), the [`Document`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#document) class includes an option for XHTML text (see `Document.textType`).  Associate an analysis document with the entities being analyzed via the `analysis` property (found in [`EvidenceReference`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#evidence-reference), [`SourceDescription`](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#source-description) and all specializations of [`Conclusion`]( https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md#conclusion)).

----
<div><a name="footnote1" /><a href="#footnoteref1">1</a>. Thomas W. Jones, <i>Mastering Genealogical Proof</i> (Arlington, VA: National Genealogical Society, 2013), 139.</div>
<div><a name="footnote2" /><a href="#footnoteref2">2</a>. Jones, <i>Mastering Genealogical Proof</i>, 136.</div>
<div><a name="footnote3" /><a href="#footnoteref3">3</a>. Jones, <i>Mastering Genealogical Proof</i>, 138-9.</div>
<div><a name="footnote4" /><a href="#footnoteref4">4</a>. Jones, <i>Mastering Genealogical Proof</i>, 133.</div>