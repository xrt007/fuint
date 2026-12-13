import { pluginBabel } from '@rsbuild/plugin-babel'
// import {pluginEslint} from "@rsbuild/plugin-eslint";
import { defineConfig, loadEnv } from '@rsbuild/core'
import { pluginVue2 } from '@rsbuild/plugin-vue2'
import { pluginVue2Jsx } from '@rsbuild/plugin-vue2-jsx'
import { pluginSass } from '@rsbuild/plugin-sass'
// const ESLintWebpackPlugin = require('eslint-rspack-plugin');
import FileManagerPlugin from 'filemanager-webpack-plugin'

const path = require('path')

function resolve(dir) {
  return path.join(__dirname, dir)
}

const CompressionPlugin = require('compression-webpack-plugin')
const { publicVars } = loadEnv({ prefixes: ['VUE_APP_'] })

const name = process.env.VUE_APP_TITLE || '兴创收银系统' // 网页标题

const port = Number(process.env.port || process.env.npm_config_port || 3091) // 端口

const serverUrl = process.env.VUE_APP_SERVER_URL || 'https://card.nmxcvip.com'

export default defineConfig({
  plugins: [
    pluginBabel({
      include: /\.(?:jsx|tsx|js|vue)$/,
      // 建议 exclude node_modules 目录以提升构建性能
      exclude: /[\\/]node_modules[\\/]/
    }),
    // pluginEslint({
    //   enable: true,
    //   eslintPluginOptions: {
    //     extensions: ["js", "jsx", "mjs", "cjs", "ts", "tsx", "mts", "cts", "vue"],
    //     exclude: [
    //       "node_modules",
    //       "dist", // -> rsbuildConfig.output.distPath.root
    //     ],
    //   }
    // }),
    pluginSass(),
    pluginVue2(),
    pluginVue2Jsx()
  ],
  html: {
    template: './public/index.html'
  },
  source: {
    // 指定入口文件
    entry: {
      index: resolve('/src/main.js')
    },
    define: publicVars
  },
  dev: {
    assetPrefix: process.env.VUE_APP_PUBLIC_PATH
  },
  output: {
    assetPrefix: process.env.VUE_APP_PUBLIC_PATH,
    distPath: {
      root: 'dist',
      html: './',
      js: 'assets/js',
      jsAsync: 'assets/js/async',
      css: 'assets/css',
      cssAsync: 'assets/css/async',
      svg: 'assets/svg',
      font: 'assets/font',
      wasm: 'assets/wasm',
      image: 'assets/image',
      media: 'assets/media',
      assets: 'assets/assets'
    },
    sourceMap: false
  },
  server: {
    host: '0.0.0.0',
    port: port,
    open: true,
    proxy: {
      // detail: https://cli.vuejs.org/config/#devserver-proxy
      [process.env.VUE_APP_BASE_API]: {
        target: serverUrl,
        changeOrigin: true,
        pathRewrite: {
          ['^' + process.env.VUE_APP_BASE_API]: ''
        }
      }
    }
  },
  tools: {
    rspack: {
      name: name,
      resolve: {
        alias: {
          '@': resolve('./src')
        },
        extensions: ['.mjs', '.js', '.jsx', '.vue', '.json', '.wasm']
      },
      plugins: [
        // new ESLintWebpackPlugin(
        //   {
        //     extensions: [
        //       '.js',
        //       '.jsx',
        //       '.vue'
        //     ],
        //     cache: true,
        //     failOnWarning: false,
        //     failOnError: false,
        //   }
        // ),
        new CompressionPlugin({
          test: /\.(js|css|html)?$/i, // 压缩文件格式
          filename: '[path][base].gz[query]', // 压缩后的文件名
          algorithm: 'gzip', // 使用gzip压缩
          minRatio: 0.6 // 压缩率小于1才会压缩
        })
        // ...(import.meta.env.PROD ? [new FileManagerPlugin({
        //     events: {
        //         onEnd: {
        //             archive: [
        //                 {
        //                     source: 'dist',
        //                     destination: 'dist.zip',
        //                     options: {
        //                         globOptions: {
        //                             ignore: ['web.config'],
        //                         },
        //                     }
        //                 },
        //             ],
        //         },
        //     },
        // })] : [])
      ]
    },
    bundlerChain(config) {
      // config.plugins.delete('preload') // TODO: need test
      // config.plugins.delete('prefetch') // TODO: need test

      // set svg-sprite-loader
      config.module.rule('svg').exclude.add(resolve('src/assets/icons')).end()
      config.module
        .rule('icons')
        .test(/\.svg$/)
        .include.add(resolve('src/assets/icons'))
        .end()
        .use('svg-sprite-loader')
        .loader('svg-sprite-loader')
        .options({
          symbolId: 'icon-[name]'
        })
        .end()

      // config.when(process.env.NODE_ENV !== 'development', (config) => {
      //   config.optimization.splitChunks({
      //     chunks: 'all',
      //     cacheGroups: {
      //       libs: {
      //         name: 'chunk-libs',
      //         test: /[\\/]node_modules[\\/]/,
      //         priority: 10,
      //         chunks: 'initial' // only package third parties that are initially dependent
      //       },
      //       elementUI: {
      //         name: 'chunk-elementUI', // split elementUI into a single package
      //         priority: 20, // the weight needs to be larger than libs and app or it will be packaged into libs or app
      //         test: /[\\/]node_modules[\\/]_?element-ui(.*)/ // in order to adapt to cnpm
      //       },
      //       commons: {
      //         name: 'chunk-commons',
      //         test: resolve('src/components'), // can customize your rules
      //         minChunks: 3, //  minimum common number
      //         priority: 5,
      //         reuseExistingChunk: true
      //       }
      //     }
      //   })
      //   config.optimization.runtimeChunk('single'),
      //     {
      //       from: path.resolve(__dirname, './public/robots.txt'), // 防爬虫文件
      //       to: './' // 到根目录下
      //     }
      // })
    }
  },
  performance: {
    // 代码分割配置
    chunkSplit: {
      strategy: 'split-by-module'
      // strategy: 'split-by-size',
      // minSize: 30000,
      // maxSize: 500000,
    },
    removeConsole: true // 生产模式构建时，是否自动移除代码中所有的 console.[methodName]
    // bundleAnalyze: {}, // 开启分析产物体积，生成 ./dist/report-web.html 文件
  }
})
