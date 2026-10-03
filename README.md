Check out <https://github.com/dcdunkan/retlab>.

> Latest Etlab app version that this repository supports: [3.45.00](./in.etuwa.app-3.45.00.apk) (Updated on 1 October 2026, according to Google Play Store).
>
> **What's new says**: "introduced a new feature self-study."

When is this updated? When I'm bored or when Etlab mess it up again in production.

### HELP NEEDED FOR MAINTAINENCE!

If you can help me maintain this, that'd be great. Etlab people have been using
toooo much AI and breaking every "correct" assumptions I had about the
decompiled source code. New features are implemented wildly different from
the rest of the application & legacy codebase, introducing new bugs in the extraction script.
This affects the flow of the development of [Retlab](https://ret.dunked.dev).

### What's this?

Etlab's APIs are not publicly documented. Neither their non-existent terms & conditions nor privacy policy say anything about decompiling the end-user APK and finding out the "publicly" available API calls to emitate their application.
So, to build [Ret](https://github.com/dcdunkan/retlab), I needed their APIs & models. I could've done it by hand when needed, but what's the fun in that?
It becomes fun when you find out that there exists APIs to get the [list of placement companies](./compiled_company_list.txt) that have been to TKMCE (or all institutions??? no way).
It becomes fun when you try all the routes and see the shitty formatted, but VERY unnecessarily rich amount of data.
And it becomes way more fun when you track what Etlab changes and see the tiny fixes and new "hidden" features and all. So, yeah its fun.

You'll get an idea what this does if you read the following steps to run this:

## Steps

1. Extract Etlab APK. (Use a [good launcher](https://github.com/MM2-0/Kvaesitso), APKExtractor or some site)
2. Decompile it using [JADX](https://github.com/skylot/jadx) (I'm on 1.5.6)
3. Export the "in.etuwa" as Java output ("Code" option)
4. Paste into decompiled/(in.etuwa/app...)
5. Generate the following by running `pnpm run build`:
    - Types ([models.d.ts](./generated/models.d.ts))
    - API Endpoints ([api-endpoints.ts](./generated/api-endpoints.ts))
    - Hoppscotch compatible API collection (for all routes) ([hoppscotch-collection.json](./generated/hoppscotch-collection.json))
6. Import the generated collection JSON to Hoppscotch or Postman to view it.

#### TODO

- Currently only `application/json` requests are documented. Need to document
  `application/x-www-form-urlencoded` and `multipart/form-data`.
- Search for "todo", that's all left to do.
