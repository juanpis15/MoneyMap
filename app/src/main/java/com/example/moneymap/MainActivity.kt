package com.example.moneymap

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.util.Log
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import androidx.appcompat.widget.Toolbar
import android.widget.Button
import android.widget.TextView
import android.view.View
import android.view.ViewGroup
import android.view.LayoutInflater
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.navigation.NavigationView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.example.moneymap.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var drawerToggle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // OBTENER REFERENCIAS CORRECTAS USANDO findViewById
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        val drawerLayout: DrawerLayout = findViewById(R.id.drawer_layout)
        val navView: NavigationView = findViewById(R.id.nav_view)
        val fab: FloatingActionButton = findViewById(R.id.fab)

        // CONFIGURAR TOOLBAR
        setSupportActionBar(toolbar)

        Log.d("MoneyMap", "DrawerLayout: $drawerLayout")
        Log.d("MoneyMap", "NavigationView: $navView")
        Log.d("MoneyMap", "Toolbar: $toolbar")

        setupNavigationDrawer(drawerLayout, navView, toolbar)

        // FAB
        fab.setOnClickListener { view ->
            Snackbar.make(view, "Agregar nuevo gasto", Snackbar.LENGTH_LONG)
                .setAction("Abrir") {
                    // TODO: Abrir pantalla de agregar gasto
                }
                .show()
        }

        // Cargar fragmento inicial
        if (savedInstanceState == null) {
            loadFragment(PerfilFragment())
            navView.setCheckedItem(R.id.nav_perfil)
            Log.d("MoneyMap", "Fragmento inicial cargado")
        }

        // Manejo del botón back
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    finish()
                }
            }
        })
    }

    private fun setupNavigationDrawer(
        drawerLayout: DrawerLayout,
        navView: NavigationView,
        toolbar: Toolbar
    ) {
        Log.d("MoneyMap", "Configurando Navigation Drawer...")

        // Configurar NavigationView
        navView.setNavigationItemSelectedListener(this)
        Log.d("MoneyMap", "NavigationItemListener configurado")

        // Configurar DrawerToggle
        drawerToggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(drawerToggle)
        drawerToggle.syncState()
        Log.d("MoneyMap", "DrawerToggle configurado")
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        Log.d("MoneyMap", "Item seleccionado: ${item.title}")

        when (item.itemId) {
            R.id.nav_perfil -> {
                loadFragment(PerfilFragment())
                title = "Perfil Financiero"
            }
            R.id.nav_fotos -> {
                loadFragment(FotosFragment())
                title = "Galería de Recibos"
            }
            R.id.nav_videos -> {
                loadFragment(VideosFragment())
                title = "Videos Educativos"
            }
            R.id.nav_web -> {
                loadFragment(WebFragment())
                title = "Servicios Bancarios"
            }
            R.id.nav_acciones -> {
                loadFragment(AccionesFragment())
                title = "Acciones Rápidas"
            }
            R.id.nav_reportes -> {
                loadFragment(ReportesFragment())
                title = "Reportes e Informes"
            }
            R.id.nav_metas -> {
                loadFragment(MetasFragment())
                title = "Metas de Ahorro"
            }
            R.id.nav_calculadora -> {
                loadFragment(CalculadoraFragment())
                title = "Calculadora Financiera"
            }
            R.id.nav_configuracion -> {
                loadFragment(ConfiguracionFragment())
                title = "Configuración"
            }
            R.id.nav_ayuda -> {
                loadFragment(AyudaFragment())
                title = "Ayuda y Soporte"
            }
            R.id.nav_acerca -> {
                loadFragment(AcercaFragment())
                title = "Acerca de MoneyMap"
            }
            else -> {
                Log.w("MoneyMap", "Item no reconocido: ${item.itemId}")
                return false
            }
        }

        val drawerLayout: DrawerLayout = findViewById(R.id.drawer_layout)
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    private fun loadFragment(fragment: Fragment) {
        try {
            supportFragmentManager.beginTransaction()
                .replace(R.id.nav_host_fragment_content_main, fragment)
                .commit()
            Log.d("MoneyMap", "Fragmento cargado: ${fragment::class.simpleName}")
        } catch (e: Exception) {
            Log.e("MoneyMap", "Error cargando fragmento: ${e.message}")
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return if (::drawerToggle.isInitialized && drawerToggle.onOptionsItemSelected(item)) {
            true
        } else {
            super.onOptionsItemSelected(item)
        }
    }

    override fun onPostCreate(savedInstanceState: Bundle?) {
        super.onPostCreate(savedInstanceState)
        if (::drawerToggle.isInitialized) {
            drawerToggle.syncState()
        }
    }
}

// =============================================================================
// FRAGMENTOS TEMPORALES
// =============================================================================

//class PerfilFragment : Fragment() {
//    override fun onCreateView(
//        inflater: android.view.LayoutInflater,
//        container: android.view.ViewGroup?,
//        savedInstanceState: Bundle?
//    ): android.view.View {
//        Log.d("MoneyMap", "PerfilFragment creado")
//        return android.widget.TextView(requireContext()).apply {
//            text = "Perfil Financiero\n\n• Resumen de presupuesto\n• Metas de ahorro\n• Categorías de gasto"
//            setPadding(32, 32, 32, 32)
//            textSize = 16f
//            setBackgroundColor(android.graphics.Color.parseColor("#F8F9FA"))
//        }
//    }
//}

class PerfilFragment : Fragment() {

    // Variables para las vistas
    private lateinit var tvPresupuestoTotal: TextView
    private lateinit var tvPeriodoActual: TextView
    private lateinit var tvGastado: TextView
    private lateinit var tvDisponible: TextView
    private lateinit var tvAhorro: TextView
    private lateinit var btnEditarPresupuesto: Button
    private lateinit var btnVerProgreso: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_perfil, container, false)

        // Inicializar vistas
        initializeViews(view)

        // Configurar datos
        setupData()

        // Configurar eventos
        setupClickListeners()

        return view
    }

    private fun initializeViews(view: View) {
        tvPresupuestoTotal = view.findViewById(R.id.tv_presupuesto_total)
        tvPeriodoActual = view.findViewById(R.id.tv_periodo_actual)
        tvGastado = view.findViewById(R.id.tv_gastado)
        tvDisponible = view.findViewById(R.id.tv_disponible)
        tvAhorro = view.findViewById(R.id.tv_ahorro)
        btnEditarPresupuesto = view.findViewById(R.id.btn_editar_presupuesto)
        btnVerProgreso = view.findViewById(R.id.btn_ver_progreso)
    }

    private fun setupData() {
        // En una app real, estos datos vendrían de una base de datos
        val presupuestoTotal = 2450000.0
        val gastado = 890000.0
        val ahorro = 90000.0
        val disponible = presupuestoTotal - gastado

        tvPresupuestoTotal.text = formatCurrency(presupuestoTotal)
        tvGastado.text = formatCurrency(gastado)
        tvDisponible.text = formatCurrency(disponible)
        tvAhorro.text = formatCurrency(ahorro)

        // Actualizar período
        tvPeriodoActual.text = "Presupuesto Septiembre 2025"
    }

    private fun setupClickListeners() {
        btnEditarPresupuesto.setOnClickListener {
            // TODO: Navegar a pantalla de editar presupuesto
            showSnackbar("Abriendo edición de presupuesto...")
        }

        btnVerProgreso.setOnClickListener {
            // TODO: Navegar a pantalla de progreso/reportes
            showSnackbar("Mostrando progreso detallado...")
        }
    }

    private fun formatCurrency(amount: Double): String {
        return "$${String.format("%,.0f", amount)} COP"
    }

    private fun showSnackbar(message: String) {
        view?.let { v ->
            Snackbar.make(v, message, Snackbar.LENGTH_SHORT).show()
        }
    }
}



class FotosFragment : Fragment() {

    private lateinit var recyclerFotos: RecyclerView
    private lateinit var btnTomarFoto: Button
    private lateinit var fotosAdapter: RecibosSimpleAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_fotos, container, false)

        recyclerFotos = view.findViewById(R.id.recycler_fotos)
        btnTomarFoto = view.findViewById(R.id.btn_tomar_foto)

        setupRecyclerView()
        setupClickListeners()
        loadRecibos()

        return view
    }

    private fun setupRecyclerView() {
        fotosAdapter = RecibosSimpleAdapter { recibo ->
            showSnackbar("Viendo: ${recibo.nombre}")
        }

        recyclerFotos.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = fotosAdapter
        }
    }

    private fun setupClickListeners() {
        btnTomarFoto.setOnClickListener {
            showSnackbar("Abriendo cámara...")
        }
    }

    private fun loadRecibos() {
        val recibos = listOf(
            ReciboSimple(1, "Recibo Supermercado", "15 Sep 2025"),
            ReciboSimple(2, "Factura Servicios", "10 Sep 2025"),
            ReciboSimple(3, "Ticket Gasolina", "8 Sep 2025"),
            ReciboSimple(4, "Cine", "5 Sep 2025"),
            ReciboSimple(5, "Farmacia", "3 Sep 2025")
        )

        fotosAdapter.updateRecibos(recibos)
    }

    private fun showSnackbar(message: String) {
        view?.let { v ->
            Snackbar.make(v, message, Snackbar.LENGTH_SHORT).show()
        }
    }
}
data class ReciboSimple(
    val id: Int,
    val nombre: String,
    val fecha: String
)
class RecibosSimpleAdapter(
    private val onVerClick: (ReciboSimple) -> Unit
) : RecyclerView.Adapter<RecibosSimpleAdapter.ViewHolder>() {

    private var recibos = listOf<ReciboSimple>()

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNombre: TextView = itemView.findViewById(R.id.tv_nombre_recibo)
        val tvFecha: TextView = itemView.findViewById(R.id.tv_fecha_recibo)
        val btnVer: Button = itemView.findViewById(R.id.btn_ver_recibo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recibo, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val recibo = recibos[position]

        holder.tvNombre.text = recibo.nombre
        holder.tvFecha.text = recibo.fecha
        holder.btnVer.setOnClickListener { onVerClick(recibo) }
    }

    override fun getItemCount() = recibos.size

    fun updateRecibos(nuevosRecibos: List<ReciboSimple>) {
        recibos = nuevosRecibos
        notifyDataSetChanged()
    }
}

class VideosFragment : Fragment() {

    private lateinit var recyclerVideos: RecyclerView
    private lateinit var tvVideoActual: TextView
    private lateinit var videosAdapter: VideosSimpleAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_videos, container, false)

        recyclerVideos = view.findViewById(R.id.recycler_videos)
        tvVideoActual = view.findViewById(R.id.tv_video_actual)

        setupRecyclerView()
        loadVideos()

        return view
    }

    private fun setupRecyclerView() {
        videosAdapter = VideosSimpleAdapter { video ->
            onVideoClick(video)
        }

        recyclerVideos.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = videosAdapter
        }
    }

    private fun loadVideos() {
        val videos = listOf(
            VideoSimple(1, "Cómo crear un presupuesto mensual", "5:30", false),
            VideoSimple(2, "Técnicas de ahorro para principiantes", "8:15", true),
            VideoSimple(3, "Inversiones básicas para jóvenes", "12:40", false),
            VideoSimple(4, "Control de gastos hormiga", "6:25", false),
            VideoSimple(5, "Planificación financiera familiar", "10:00", true)
        )

        videosAdapter.updateVideos(videos)
    }

    private fun onVideoClick(video: VideoSimple) {
        tvVideoActual.text = video.titulo
        showSnackbar("Reproduciendo: ${video.titulo}")
    }

    private fun showSnackbar(message: String) {
        view?.let { v ->
            Snackbar.make(v, message, Snackbar.LENGTH_SHORT).show()
        }
    }
}

// Modelo simplificado para video
data class VideoSimple(
    val id: Int,
    val titulo: String,
    val duracion: String,
    val esFavorito: Boolean
)

// Adapter simplificado
class VideosSimpleAdapter(
    private val onVideoClick: (VideoSimple) -> Unit
) : RecyclerView.Adapter<VideosSimpleAdapter.ViewHolder>() {

    private var videos = listOf<VideoSimple>()

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitulo: TextView = itemView.findViewById(R.id.tv_titulo_video)
        val tvDuracion: TextView = itemView.findViewById(R.id.tv_duracion_video)
        val tvEstado: TextView = itemView.findViewById(R.id.tv_estado_video)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_video, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val video = videos[position]

        holder.tvTitulo.text = video.titulo
        holder.tvDuracion.text = "Duración: ${video.duracion}"

        // Mostrar estrella si es favorito
        if (video.esFavorito) {
            holder.tvEstado.visibility = View.VISIBLE
            holder.tvEstado.text = "⭐"
        } else {
            holder.tvEstado.visibility = View.GONE
        }

        holder.itemView.setOnClickListener { onVideoClick(video) }
    }

    override fun getItemCount() = videos.size

    fun updateVideos(nuevosVideos: List<VideoSimple>) {
        videos = nuevosVideos
        notifyDataSetChanged()
    }
}

class WebFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_web, container, false)

        setupButtons(view)

        return view
    }

    private fun setupButtons(view: View) {
        view.findViewById<Button>(R.id.btn_bancolombia).setOnClickListener {
            abrirServicio("Bancolombia", "https://www.bancolombia.com")
        }

        view.findViewById<Button>(R.id.btn_bogota).setOnClickListener {
            abrirServicio("Banco de Bogotá", "https://www.bancodebogota.com")
        }

        view.findViewById<Button>(R.id.btn_davivienda).setOnClickListener {
            abrirServicio("Davivienda", "https://www.davivienda.com")
        }

        view.findViewById<Button>(R.id.btn_bbva).setOnClickListener {
            abrirServicio("BBVA", "https://www.bbva.com.co")
        }

        view.findViewById<Button>(R.id.btn_inversiones).setOnClickListener {
            abrirServicio("Herramientas de Inversión", "https://www.investing.com")
        }
    }

    private fun abrirServicio(nombre: String, url: String) {
        showSnackbar("Abriendo $nombre...")
        // TODO: En producción, abrir WebView o navegador externo
        // val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        // startActivity(intent)
    }

    private fun showSnackbar(message: String) {
        view?.let { v ->
            Snackbar.make(v, message, Snackbar.LENGTH_SHORT).show()
        }
    }
}

class AccionesFragment : Fragment() {
    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: android.view.ViewGroup?,
        savedInstanceState: Bundle?
    ): android.view.View {
        return android.widget.TextView(requireContext()).apply {
            text = "Acciones Rápidas\n\n• Registrar gastos\n• Crear presupuestos\n• Ver informes\n• Exportar datos"
            setPadding(32, 32, 32, 32)
            textSize = 16f
            setBackgroundColor(android.graphics.Color.parseColor("#F8F9FA"))
        }
    }
}

class ReportesFragment : Fragment() {
    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: android.view.ViewGroup?,
        savedInstanceState: Bundle?
    ): android.view.View {
        return android.widget.TextView(requireContext()).apply {
            text = "Reportes e Informes\n\n• Gráficos de gastos\n• Análisis mensual\n• Exportar PDF/Excel"
            setPadding(32, 32, 32, 32)
            textSize = 16f
            setBackgroundColor(android.graphics.Color.parseColor("#F8F9FA"))
        }
    }
}

class MetasFragment : Fragment() {
    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: android.view.ViewGroup?,
        savedInstanceState: Bundle?
    ): android.view.View {
        return android.widget.TextView(requireContext()).apply {
            text = "Metas de Ahorro\n\n• Crear metas\n• Seguimiento progreso\n• Recordatorios"
            setPadding(32, 32, 32, 32)
            textSize = 16f
            setBackgroundColor(android.graphics.Color.parseColor("#F8F9FA"))
        }
    }
}

class CalculadoraFragment : Fragment() {
    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: android.view.ViewGroup?,
        savedInstanceState: Bundle?
    ): android.view.View {
        return android.widget.TextView(requireContext()).apply {
            text = "Calculadora Financiera\n\n• Calculadora de interés\n• Simulador de ahorro\n• Conversiones"
            setPadding(32, 32, 32, 32)
            textSize = 16f
            setBackgroundColor(android.graphics.Color.parseColor("#F8F9FA"))
        }
    }
}

class ConfiguracionFragment : Fragment() {
    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: android.view.ViewGroup?,
        savedInstanceState: Bundle?
    ): android.view.View {
        return android.widget.TextView(requireContext()).apply {
            text = "Configuración\n\n• Ajustes de usuario\n• Preferencias\n• Seguridad"
            setPadding(32, 32, 32, 32)
            textSize = 16f
            setBackgroundColor(android.graphics.Color.parseColor("#F8F9FA"))
        }
    }
}

class AyudaFragment : Fragment() {
    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: android.view.ViewGroup?,
        savedInstanceState: Bundle?
    ): android.view.View {
        return android.widget.TextView(requireContext()).apply {
            text = "Ayuda y Soporte\n\n• FAQ\n• Contacto\n• Tutoriales"
            setPadding(32, 32, 32, 32)
            textSize = 16f
            setBackgroundColor(android.graphics.Color.parseColor("#F8F9FA"))
        }
    }
}

class AcercaFragment : Fragment() {
    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: android.view.ViewGroup?,
        savedInstanceState: Bundle?
    ): android.view.View {
        return android.widget.TextView(requireContext()).apply {
            text = "Acerca de MoneyMap\n\nVersión: 1.0\n\nDesarrollado por:\nEsteban Andrés Ramos Urrego\nDiego Fernando Basante Zambrano\nLeonardo David Villarroel Perez\nJuan Pablo Alonso Torres\nRobert de Jesús Beltrán Hernández"
            setPadding(32, 32, 32, 32)
            textSize = 16f
            setBackgroundColor(android.graphics.Color.parseColor("#F8F9FA"))
        }
    }
}