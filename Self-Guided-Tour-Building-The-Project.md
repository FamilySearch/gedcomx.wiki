Next Stop: Building The Project
-------------------------------

Now [back to Github](https://github.com/FamilySearch/gedcomx). We're going to walk you through building project.
Actually, there are two builds: one for the source and one for the site.

Hold on tight; we're going to go fast.

### Building the Source ###

The project source is a set of types and properties defined and documented in [[Java|http://en.wikipedia.org/wiki/Java_%28programming_language%29]].
The build engine is [Maven](http://maven.apache.org). So in order to build the project, you're going to need
to get your environment set up:

1. [Set up Git](http://help.github.com/set-up-git-redirect)
2. [Install Java](http://java.com/en/download/)
3. [Install Maven](http://maven.apache.org/download.html)

Once you've got all that set up, you should be able to build the project from source. From the command prompt:

```
git clone git@github.com:FamilySearch/gedcomx.git
cd gedcomx
mvn install
```

That's it! You just built the project.

todo: tour the relevant libraries and Java tools that are being used.