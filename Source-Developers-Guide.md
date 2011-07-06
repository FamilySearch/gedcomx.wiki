* [[General Developers Guide|Developers Guide]]
* [[Source Profile]]
* [Source Namespace](namespaces/gxs.html)
* [[Code]]

Introduction
------------

The GEDCOM X source model provides the data structures that are used for defining genealogical sources. For the sake of clarity, GEDCOM X
distinguishes between a _source_ and a _physical artifact_. When GEDCOM X uses the term _source_ it refers to the GEDCOM X source entity,
which is the structured digital data tha describes the _physical artifact_ that can (usually) be touched or heard or felt by a human.
GEDCOM X sources _cite_ their physical artifacts.

There are three important parts to a source:

1. The media for the source
2. The metadata of the source
3. The contents of the source

The _media_ for the source is the raw digitized version of the physical artifact. This is most often a digital image of a book, census or photo,
but it could also be an audio or video file.

The _metadata_ of the source is data "about" the source. Metadata includes things like the title, publisher, publication date, author,
and (especially important to genealogical research) the bibliographic citation for the source. GEDCOM X uses the
[[Dublin Core Metadata Initiative|http://dublincore.org/]] to define standard source metadata.

The _contents_ of the source are modeled by the [[Record Profile]].

For details about the structure of a source and to see an example of the source in XML and JSON, see the [Source Data Type](namespaces/gxs_source.html).
