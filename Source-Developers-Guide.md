* [[General Developers Guide|Developers Guide]]
* [[Source Profile]]
* [Source Namespace](namespaces/gxs.html)
* [[Code]]

Introduction
------------

The GEDCOM X source model provides the data structures that are used for describing genealogical sources. Sources can take
many forms, including _physical artifacts_ like books, grave stones, and census records as well as _digital artifacts_ like
digital images. The notion of a "source" is always relative to what is citing it as a source. For example, an online image
isn't considered a "source" except from the perspective of the data that cites it as such.

You'll soon notice that there is no object named "source" in the GEDCOM X model because a source can take the
form of many different things. There _is_ an object named [source description](namespaces/gxs_el_sourceDescription.html) which
is used to _describe_ a source in terms of its metadata (e.g. title, bibliographic citation, etc.). The `source description`
object is used primarily to describe sources that don't carry their own metadata in digital form such as a physical artifact
or an image on somebody's website.

Data Model
----------

The following is a [[UML|http://en.wikipedia.org/wiki/Unified_Modeling_Language]] diagram of the source model.
To see it closer, click on the image.

<a href="source-uml.png"><img src="source-uml.png" width="800" alt="Source UML"/></a>

The Source Description
----------------------

The basic entity for modeling the description of a source is the [source description](namespaces/gxs_el_sourceDescription.html).
A `source description` can be created when an artifact that doesn't carry its own source metadata is cited as a source. Such a
description should have a [type](namespaces/gxt_sourceType.html) of `physical_artifact` if it doesn't have an online presence.
If it _does_ have an online presence, it should have a [type](namespaces/gxt_sourceType.html) of `digital_artifact` and
the `about` attribute of the description should be populated with the URI of the source.

Note that the `source description` defines an attribute named `sources` of type `source reference` which should be used to model
the concept of the "source of the source", which is important to determine the validity and accuracy of genealogical data.

Note also that most of the definition `source description` is a subset of the definition of the [Dublin Core Metadata
Description](namespaces/dcterms_dublinCoreMetadata.html) specified in the [[Metadata Profile]]. The two definitions could be used
as alternate representations of the same resource. The redundancy is noted, but the definition of a `source description` is
considered useful because it is significantly easier to consume and conforms to the style and principles of the GEDCOM X
standard.

Referencing Sources
-------------------

The source model defines the standard way of referencing sources. This is done using a [source reference](namespaces/gxs_sourceReference.html).
The `source reference` defines a URI link to the source, which will be one of many different types. The type of the source being
referenced can be provided using the `type` attribute of the source reference.

When a reference is made to a physical artifact, the source reference type should be `physical_artifact` and the URI of the source
reference should resolve to an instance of `source description`. When a reference is made to a digital artifact that doesn't carry
its own source metadata, the source reference type should be `digital_artifact` and the URI of the source reference _may_ resolve
to an instance of `source description`, but it could also resolve to the actual digital artifact.

### Qualifying Source References ###

Source references may be "qualified", or narrowed to point to a particular "piece" of the source. An example of a qualified source
reference is a bounding box on an image. The `source reference` object defines a `qualifiers` attribute which simply defines a set
of name-value pairs defining the qualifiers. Known qualifier names are specified by the
[source qualifier attribute](namespaces/gxs_sourceQualifierAttribute.html) enumeration.