Quick Links
-----------

* [[Home|http://gedcomx.org/Home]]
* [[Official Repository|https://github.com/FamilySearch/gedcomx]]
* [[Wiki|https://github.com/FamilySearch/gedcomx/wiki]]
* [[Issue Tracker|https://github.com/FamilySearch/gedcomx/issues]]

Getting Started
---------------

The GEDCOM X project is maintained at [[Github|https://github.com]], allowing us to
leverage the powerful collaboration features that Github provides.

If you haven't worked with Git yet, now's the time to start! (We promise, you'll never go back.) Github
has accumulated a lot of great resources on how to get started at [[github:help|http://help.github.com/]].
Get familiar with the Github [[M.O.|http://en.wiktionary.org/wiki/modus_operandi]], and take particular
note of how to [[fork a repo|http://help.github.com/fork-a-repo]], how to
[[send a pull request|http://help.github.com/pull-requests/]], and how to [[be social|http://help.github.com/be-social/]].

To get started with Git, we'd recommend [[Pro Git|http://progit.org/]].

GEDCOM X Development Platform
-----------------------------

The official GEDCOM X repository is established by [[FamilySearch|http://familysearch.org]] at
[[FamilySearch/gedcomx|https://github.com/FamilySearch/gedcomx]]. Issues are managed by the
[[issue tracker|https://github.com/FamilySearch/gedcomx/issues]]. Documentation is managed
[[by the wiki|https://github.com/FamilySearch/gedcomx/wiki]].

Continuous development is generously supported by [[CloudBees|http://cloudbees.com/]] through
their [[open source program|http://www.cloudbees.com/foss/]]. Builds of the
GEDCOM X model, schemas, and site are done by the [[GEDCOM Jenkins instance|https://gedcom.ci.cloudbees.com//]].
The [[gedcomx.org|http://gedcomx.org]] site is powered by a [[RUN@cloud|http://cloudbees.com/run.cb]]
instance paid for by [[FamilySearch|http://familysearch.org]].

The GEDCOM X schemas and interfaces are defined in [[Java|http://en.wikipedia.org/wiki/Java_%28programming_language%29]].
The [[XML|http://en.wikipedia.org/wiki/Xml]] structures are defined using [[JAXB|http://en.wikipedia.org/wiki/JAXB]]. The
[[REST|http://en.wikipedia.org/wiki/Representational_State_Transfer]] interfaces are defined using
[[JAX-RS|http://en.wikipedia.org/wiki/Java_API_for_RESTful_Web_Services]]. The [[JSON|http://en.wikipedia.org/wiki/Json]]
structures are defined using the [[Jackson|http://jackson.codehaus.org/]] library. Documentation of the schemas and
interfaces are pulled from the Java source code using [[Enunciate|http://enunciate.codehaus.org]]. Enunciate also generates
stubs for GEDCOM X client-side libraries.

Contributing Patches, Proposals, and Extensions
-----------------------------------------------

If GEDCOM X is missing something, please consider making it better! Don't be shy about 
[[forking the repo|http://help.github.com/fork-a-repo]] and [[sending a pull request|http://help.github.com/pull-requests]].
Also use the [[issue tracker|https://github.com/FamilySearch/gedcomx/issues]] to open up
and issue and start a conversation. For larger changes (such as a new GEDCOM X profile), you 
may need to create a new document on the [[wiki|https://github.com/FamilySearch/gedcomx/wiki]] that defines 
the formal proposal.