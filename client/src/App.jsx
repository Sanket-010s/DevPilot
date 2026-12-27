
import './App.css'
import { ThemeProvider } from "./components/provider/theme-provider"
import ModeToggle from "./components/provider/mode-toggle"
import QueryProvider from './components/provider/query-provider'

function App() {

  return (
    <>
    <QueryProvider>
      <ThemeProvider defaultTheme="dark" storageKey="vite-ui-theme">
      <ModeToggle />
      

      </ThemeProvider>
    </QueryProvider>
     
    </>
  )
}

export default App
