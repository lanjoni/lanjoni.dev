# lanjoni.dev

Static personal blog and Markdown article site built with ClojureScript, [UIx](https://github.com/pitch-io/uix), [Reitit](https://github.com/metosin/reitit), and Tailwind CSS. No backend is required.

## Development

Install Node.js 24, JDK 21, and the Clojure CLI, then run:

```sh
npm ci
npm run dev
```

- App: http://localhost:5100
- Browser tests: http://localhost:5200
- Shadow CLJS tools: http://localhost:9630

Run `npm run ci-tests` for the headless Chrome suite, or `npm run release` to build the production assets in `public`.

With [clj-kondo](https://github.com/clj-kondo/clj-kondo#installation) on your PATH, run `npm run lint` to load dependency lint settings and check `src` and `test`. Run `npm run lint-fix` to format those directories in place before linting. The Clojure CLI fetches [cljfmt](https://github.com/weavejester/cljfmt) automatically.

## Structure

- `src/dev/lanjoni/core.cljs` mounts the UIx app. `routes.cljs` defines the routes and `infra/router.cljs` exposes the current hash route through UIx context.
- `src/dev/lanjoni/panels` contains the views. The shared theme preference uses a ClojureScript atom and UIx `use-atom`, with persistence in local storage. The article view owns and cancels its Markdown request when navigating away.
- `public/css/index.css` configures Tailwind CSS and DaisyUI.
- `public/md` contains the articles. For example, `public/md/meet-datomic.md` is served at `/#/writing/meet-datomic`. Update the list in `src/dev/lanjoni/panels/writing/view.cljs` to link a new article from the writing page.

## License

This is free and unencumbered software released into the public domain. See [the Unlicense](https://unlicense.org/).
