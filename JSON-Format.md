Introduction
------------

This document defines the standard way that GEDCOM X data is serialized using JSON. It should be noted that
even though the JSON format is specified for the convenience of application developers who for various reasons
prefer it over XML, JSON should be considered non-normative within the scope of portability concerns.

Structure Definition
--------------------

The JSON structure for the GEDCOM X model is defined by each type in terms of its properties and expected values.
There is also example JSON provided for convenience. There is no [JSON schema](http://json-schema.org/) definition
for the JSON types.

Example: [Record Data Type](http://www.gedcomx.org/model/gxr_Record.html)

Type Identification
-------------------

Since JSON has no inherent mechanism for identifying object inheritance, GEDCOM X uses the property name `@type`
(note the '@' character) that is used to identify the type of the serialized object. The value of the `@type`
property is the URI to the type, which is specified in the documentation for each type. For example, see the
documentation for the [record data type](http://www.gedcomx.org/model/gxr_Record.html) and note the value of the URI.

Extensibility Support
---------------------

GEDCOM X extensions are supported as custom properties on a JSON object. The name of the property is
a URI so as to be able to support namespacing of extension elements. The value of the property is flexible and
could be a scalar, an object, or an array.

Official GEDCOM X extension elements define their own JSON name which is generally much more consumable than
a fully-qualified URI. For example, the [link element](http://www.gedcomx.org/model/gxrs_el_link.html), defines a "JSON Name"
of "link". So when the `link` element is included as an extension, its JSON property will be named "link"
instead of "http://gedcomx.org/www/v1/link" which would have been the name of the property if it weren't an
official GEDCOM X extension element.