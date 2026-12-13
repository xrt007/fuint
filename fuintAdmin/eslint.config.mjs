import js from '@eslint/js'
import globals from 'globals'
import path from 'node:path'
import { fileURLToPath } from 'node:url'
// import ts from 'typescript-eslint';
import { FlatCompat } from '@eslint/eslintrc'

const __filename = fileURLToPath(import.meta.url)
const __dirname = path.dirname(__filename)
const compat = new FlatCompat({
  baseDirectory: __dirname,
  recommendedConfig: js.configs.recommended,
  allConfig: js.configs.all
})

export default [
  ...compat.extends('eslint:recommended', 'plugin:prettier/recommended'),
  {},
  js.configs.recommended,
  // ...ts.configs.recommended,
  {
    languageOptions: {
      globals: {
        ...globals.browser,
        ...globals.node
      }
    },
    ignores: [
      'dist/*',
      'dist-pro/*',
      '*.d.ts',
      'public/*',
      '.image/*',
      'src/assets/**',
      'src/types/**',
      'src/components/**',
      'types/**',
      'src/**/iconfont/**',
      'src/utils/generator/**',
      'src/views/tool/**'
    ],

    rules: {
      'prettier/prettier': 'error'
    }
  }
]
