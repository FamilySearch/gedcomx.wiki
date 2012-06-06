GEDCOM X defines an open data model and an open serialization format for exchanging the components of the genealogical proof standard.

The following is a snippet of [Mark Tucker](http://www.thinkgenealogy.com/)'s Genealogy Research Process Map, used
with permission. Click on the image to download the full map with text, or download it directly from
[thinkgenealogy.com](http://www.thinkgenealogy.com/map/):

<div><a href="http://www.thinkgenealogy.com/wp-content/uploads/Genealogy%20Research%20Map%20v2.pdf"><img src="genealogical_research_process.png" width="740" alt="Research Process Map"></a></div>

The intent of GEDCOM X is to define a standard for modeling and exchanging the components of the research process that comprise
the [genealogical proof standard](http://www.bcgcertification.org/resources/standard.html):

* Search Reliable Sources
* Cite Each Source
* Analyze Sources, Information, and Evidence
* Resolve Conflicts
* Make a Soundly-Reasoned Conclusion

(Note that a model for defining research goals is not currently within the scope of the core GEDCOM X project, but it might
be a good candidate for a future [[GEDCOM X extension|Extensions]].)

### Search Reliable Sources ###

Since many sources (especially original sources) don't have a digital form, GEDCOM X defines a standard way to _describe_ sources. GEDCOM X
also provides for the means to exchange sources that _do_ have a digital form such as digital images.

For more information about describing sources, see [[Source Metadata Model]].

### Cite Each Source ###

GEDCOM X defines the mechanism for referencing sources and their associated descriptions. For more information, see "Source References" in
the [[Developers Guide]].

### Analyze Sources, Information, and Evidence ###

GEDCOM X defines the standard data elements that are used to model the analysis and correlation of collected information. As data is collected
and interpreted, it is organized into logical structures that correspond to concepts such as persons, relationships, and events. These
data structures are defined as part of the GEDCOM X [[Conclusion Model]].

### Resolve Conflicts ###

GEDCOM X defines data elements and types that are used in the process and to capture the results of resolving conflicts. This includes a
controlled vocabulary for stating a contributor's confidence level and notes that be attached to the data. For more information about these
concepts, see the [[Developers Guide]].

### Make a Soundly-Reasoned Conclusion ###

Every piece of evidence modeled by GEDCOM X defines an `attribution` property that supplies the contributor of the information and the proof
statement that was provided by the contributor of the information. For more information about these concepts, see the [[Developers Guide]].

Getting Started
---------------

If you're new here, try the [[Self Guided Tour]] of the project, which is designed to help you feel comfortable participating
in the project. If you'd rather not go through a tour, the [[Community]] page pretty much summarizes it.

To learn how to produce and consume GEDCOM X from your application, take a look at the [[Developers Guide]].

Some of you may actually enjoy reading formal specifications. If this is you, [[click here for the specs|Specs]].

To read the documentation on the GEDCOM X domain and its different models, try starting at [[Data Models]].

To consider how to migrate to the new standard, start at [[Migration Paths]].

If you've got a question that starts with "How does GEDCOM X handle...", try browsing through the [[Recipe Book]].

The Formal Specs
----------------

There are five distinct specifications that comprise GEDCOM X. Some specifications
build on others. The formal specifications are maintained in a version-controlled
and access-controlled repository. For more information see [[Specs]].

* [The GEDCOM X Conceptual Model](https://github.com/FamilySearch/gedcomx/blob/master/specifications/conceptual-model-specification.md)
* [The GEDCOM X XML Serialization Format](https://github.com/FamilySearch/gedcomx/blob/master/specifications/xml-format-specification.md)
* [The GEDCOM X JSON Serialization Format](https://github.com/FamilySearch/gedcomx/blob/master/specifications/json-format-specification.md)
* [The GEDCOM X Standard Header Set](https://github.com/FamilySearch/gedcomx/blob/master/specifications/standard-header-set-specification.md)
* [The GEDCOM X File Format](https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md)
