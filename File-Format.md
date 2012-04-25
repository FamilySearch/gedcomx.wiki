# File Format

This document defines the specification for the GEDCOM X File Format.

A GEDCOM X file is a bundle of digital genealogical resources. Resources references other resources,
which may be located within the same file or may be located external to the file.

Perhaps the most familiar use of a GEDCOM X file is to bundle together conclusions about a pedigree. This
research is composed of a lot of different resources such as persons, relationships, citations and images.
The GEDCOM X File Format is designed to enable the bundling of all of these resources into a single file
and to specify how each resource may reference (or link to) other resources, which are either
bundled in the same file or are located external to the file, such as in an online database.

The GEDCOM X File Format also specifies how genealogical data within the file can be digitally signed. A 
digital signature can be used to identify the provider of the data and to verify that the data was not 
modified since it was signed.

# JAR File

The GEDCOM X File Format is an extension to the [JAR file format](http://docs.oracle.com/javase/7/docs/technotes/guides/jar/jar.html)
as defined and maintained by Oracle. The JAR file format is, in turn, an extension of the [ZIP file format](http://en.wikipedia.org/wiki/ZIP_file_format).
This means that all valid GEDCOM X files are valid JAR files and valid ZIP files.

Each resource in the GEDCOM X file is defined as an entry.

# The Manifest

The manifest is an entry in the GEDCOM X file that provides metadata about the GEDCOM X file and about each of the
resources contained within the file. As defined by the [JAR specification](http://docs.oracle.com/javase/7/docs/technotes/guides/jar/jar.html),
the manifest entry is at `/META-INF/MANIFEST.MF` within the file. The metadata about the file and about each entry in the file
is supplied as Name-Value pairs grouped into Sections as specified by the JAR specification. Each Name-Value pair is referred to as an
"Attribute".

### Main Attributes

Attributes that apply globally to the GEDCOM X file are defined in the "Main" section of the manifest and are referred to as "Main Attributes".

In addition to [the attributes defined by the JAR specification](http://docs.oracle.com/javase/7/docs/technotes/guides/jar/jar.html#Main_Attributes),
the GEDCOM X file format specifies the following main attributes:

#### GX-Root

A GEDCOM X file often contains object graphs, such was when used to serialize a pedigree. The `GX-Root` attribute is an _optional_ attribute
that provides a hint for locating the root of the graph of resources contained within the file. There can be multiple `GX-Root` attributes
supplied.

#### Link

The `Link` attribute is used to provide metadata for the file using a controlled vocabulary. For more information about
the `Link` attribute, see the "Link Attributes" section below. There can be multiple `Link` attributes supplied.

Supported link metadata includes, but is not limited to, the following:

* A "self" link to provide a URI to the file.
* A [http://purl.org/dc/terms/contributor](http://dublincore.org/documents/dcmi-terms/#terms-contributor) link that identifies the
  resource in the file that describes the contributor of the file.
* A [http://purl.org/dc/terms/requires](http://dublincore.org/documents/dcmi-terms/#terms-requires) link that asserts the requirements
  that a file parser must meet before attempting to parse the file. If a file asserts a requirement that the parser cannot meet (or identify),
  the parser _should_ report an error.
* Other [Dublin Core Terms](http://dublincore.org/documents/dcmi-terms/) to describe things like a title for the file, when the file was
  created, the access rights associated with the file, the spatial or temporal coverage of the data in the file, etc.

### Per-Entry Attributes

Attributes that apply to a specific resource in the file are referred to as "Per-Entry Attributes". In addition to the [per-entry attributes
defined by the JAR specification](http://docs.oracle.com/javase/7/docs/technotes/guides/jar/jar.html#Per-Entry_Attributes), the GEDCOM X file
format supports the following per-entry attributes:

(Note that all entries in a GEDCOM X file _MUST_ supply a `Content-Type` attribute.)

#### Content-Type

The `Content-Type` attribute is **required** in all entries of a GEDCOM X file. The `Content-Type` attribute specifies how each entry
is to be parsed. If the `Content-Type` of the entry is missing or not recognized, the entry should be skipped and references to the
entry should be treated as errors.

#### ETag

The `ETag` attribute is used to supply a version for the resource. The `ETag` is specified by the HTTP specification, section
[14.19](http://www.w3.org/Protocols/rfc2616/rfc2616-sec14.html#sec14.19). See also [wikipedia](http://en.wikipedia.org/wiki/HTTP_ETag).

#### Last-Modified

The `Last-Modified` attribute is used to supply a timestamp for the modification of the resource. The `Last-Modified` attribute is specified by
the HTTP specification, section [14.29](http://www.w3.org/Protocols/rfc2616/rfc2616-sec14.html#sec14.29).

#### Link

The `Link` attribute is used to provide metadata for the entry using a controlled vocabulary. For more information about
the `Link` attribute, see the "Link Attributes" section below. There can be multiple `Link` attributes supplied.

Supported link metadata includes, but is not limited to, the following:

* A "self" link to provide a URI to the resource.
* A [http://purl.org/dc/terms/contributor](http://dublincore.org/documents/dcmi-terms/#terms-contributor) link that identifies the
  resource in the file that describes the contributor of the file.
* A [http://purl.org/dc/terms/type](http://dublincore.org/documents/dcmi-terms/#terms-type) link that identifies the type of the resource.
* Other [Dublin Core Terms](http://dublincore.org/documents/dcmi-terms/) to describe things like a title for the file, when the file was
  created, the access rights associated with the file, the spatial or temporal coverage of the data in the file, etc.

### Link Attributes

GEDCOM X identifies the `Link` attribute as both a main attribute and a per-entry attribute. The `Link` attribute is defined by
[RFC 5988](http://tools.ietf.org/html/rfc5988) and is identified within that document as the "Link header".

The GEDCOM X file format uses the `Link` attribute to provide metadata about the file and/or entries. The `rel` attribute is used
to identify the metadata property. The value of the link resolves to the value of the property. When the metadata property needs
to resolve to a literal value, the ["data" URI scheme](http://en.wikipedia.org/wiki/Data_URI_scheme) as defined by
[RFC 2397](http://tools.ietf.org/html/rfc2397) is used to resolve the value.

#### Example 1: Supplying the Contributor of a File

The following `Link` attribute would be found in the main section of the manifest file. It identifies the resource supplied at the
entry `/contributors/1234-ABCD` as the contributor for the file.

<pre>Link: &lt;/contributors/1234-ABCD&gt;; rel="http://purl.org/dc/terms/contributor"</pre>

#### Example 2: Supplying a Title of a Resource

The following snippet is an example of a section of the manifest file that supplies the attributes for a source description contained
in the file. The name of the entry is `/sources/8765-ZYXW`. The title of the resource might be supplied as a convenience for display
purposes, such as if the parser wants to display a summary of the file without parsing the entire file.

<pre>Name: /sources/8765-ZYXW
Link: &lt;data:,1880%20U.S.%20Census&gt;; rel="http://purl.org/dc/terms/title"</pre>

#### Example 3: Supplying the Online URI of a Resource

The following snippet is an example of a section of the manifest file that supplies the attributes for a person resource contained
in the file. The name of the entry is `/persons/5768-THGR`. The online URI of the resource is supplied as a "self" link.

<pre>Name: /persons/5768-THGR
Link: &lt;https://example.com/persons/5768-THGR&gt;; rel="self"</pre>

# Local Resource References

Resources in a GEDCOM X file refer to other resources in the file using URIs. If a resource refers to an external resource, such
as an online resource, the URI must be an absolute URI. References to resources that are contained within the same GEDCOM X file
are referred to as local resource references. Local references take the form of a relative URI that is to be resolved to an entry per
[RFC 3986 Section 5](http://tools.ietf.org/html/rfc3986#section-5).

For example, consider a relationship found in a GEDCOM X file that refers to two persons, one contained within the same GEDCOM X
file as the relationship and the other presumably found external to the file in an online database:

<pre class="prettyprint lang-xml">
&lt;relationship xmlns="http://gedcomx.org/conclusion/v1"
        xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#">
  ...
  &lt;person1 rdf:resource="/persons/12345-ABCDE"/>
  &lt;person2 rdf:resource="https://example.com/persons/98765-ZYXWV"/>
  ...
&lt;/person>
</pre>

