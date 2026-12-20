import 'dart:async';
import 'package:flutter/material.dart';
import 'models.dart';
import 'state.dart';

const brand = Color(0xFFE65100);

void main() => runApp(MiSuperApp());

class MiSuperApp extends StatelessWidget {
  MiSuperApp({super.key});
  final state = AppState();
  @override
  Widget build(BuildContext context) => Scope(
        state: state,
        child: MaterialApp(
          title: 'Mi Súper',
          debugShowCheckedModeBanner: false,
          theme: ThemeData(
            colorScheme: ColorScheme.fromSeed(seedColor: brand),
            useMaterial3: true,
            appBarTheme: const AppBarTheme(
                backgroundColor: brand, foregroundColor: Colors.white),
          ),
          home: const Splash(),
        ),
      );
}

class Splash extends StatefulWidget {
  const Splash({super.key});
  @override
  State<Splash> createState() => _SplashState();
}

class _SplashState extends State<Splash> {
  @override
  void initState() {
    super.initState();
    Timer(const Duration(seconds: 2), () {
      if (!mounted) return;
      Navigator.pushReplacement(
          context, MaterialPageRoute(builder: (_) => const Login()));
    });
  }

  @override
  Widget build(BuildContext context) => const Scaffold(
        backgroundColor: brand,
        body: Center(
          child: Column(mainAxisSize: MainAxisSize.min, children: [
            Icon(Icons.shopping_basket, size: 96, color: Colors.white),
            SizedBox(height: 12),
            Text('Mi Súper',
                style: TextStyle(
                    color: Colors.white,
                    fontSize: 32,
                    fontWeight: FontWeight.bold)),
          ]),
        ),
      );
}

class Login extends StatefulWidget {
  const Login({super.key});
  @override
  State<Login> createState() => _LoginState();
}

class _LoginState extends State<Login> {
  final email = TextEditingController();
  final pass = TextEditingController();
  bool hide = true;

  void enter(String name) {
    Scope.of(context).login(name);
    Navigator.pushReplacement(
        context, MaterialPageRoute(builder: (_) => const Shell()));
  }

  @override
  Widget build(BuildContext context) => Scaffold(
        body: SafeArea(
          child: ListView(padding: const EdgeInsets.all(24), children: [
            const SizedBox(height: 40),
            const Icon(Icons.shopping_basket, size: 72, color: brand),
            const SizedBox(height: 8),
            const Center(
                child: Text('Inicia sesión',
                    style:
                        TextStyle(fontSize: 24, fontWeight: FontWeight.bold))),
            const SizedBox(height: 32),
            TextField(
                controller: email,
                keyboardType: TextInputType.emailAddress,
                decoration: const InputDecoration(
                    labelText: 'Correo', border: OutlineInputBorder())),
            const SizedBox(height: 16),
            TextField(
                controller: pass,
                obscureText: hide,
                decoration: InputDecoration(
                    labelText: 'Contraseña',
                    border: const OutlineInputBorder(),
                    suffixIcon: IconButton(
                        icon: Icon(
                            hide ? Icons.visibility : Icons.visibility_off),
                        onPressed: () => setState(() => hide = !hide)))),
            const SizedBox(height: 24),
            FilledButton(
                style: FilledButton.styleFrom(
                    backgroundColor: brand, minimumSize: const Size(0, 48)),
                onPressed: () => enter(email.text.isEmpty
                    ? 'Invitado'
                    : email.text.split('@').first),
                child: const Text('Entrar')),
            TextButton(
                onPressed: () => enter('Invitado'),
                child: const Text('Continuar como invitado')),
          ]),
        ),
      );
}

class Shell extends StatefulWidget {
  const Shell({super.key});
  @override
  State<Shell> createState() => _ShellState();
}

class _ShellState extends State<Shell> {
  int tab = 0;
  @override
  Widget build(BuildContext context) {
    final s = Scope.of(context);
    final pages = [const Home(), const Departments(), const Favorites(), const Account()];
    return Scaffold(
      appBar: AppBar(
        title: const Text('Mi Súper'),
        actions: [
          IconButton(
            icon: Badge(
                isLabelVisible: s.cartCount > 0,
                label: Text('${s.cartCount}'),
                child: const Icon(Icons.shopping_cart)),
            onPressed: () => Navigator.push(
                context, MaterialPageRoute(builder: (_) => const Cart())),
          ),
        ],
      ),
      body: pages[tab],
      bottomNavigationBar: NavigationBar(
        selectedIndex: tab,
        onDestinationSelected: (i) => setState(() => tab = i),
        destinations: const [
          NavigationDestination(icon: Icon(Icons.home), label: 'Inicio'),
          NavigationDestination(icon: Icon(Icons.grid_view), label: 'Categorías'),
          NavigationDestination(icon: Icon(Icons.favorite), label: 'Favoritos'),
          NavigationDestination(icon: Icon(Icons.person), label: 'Cuenta'),
        ],
      ),
    );
  }
}

class Home extends StatelessWidget {
  const Home({super.key});
  @override
  Widget build(BuildContext context) => ListView(children: [
        Padding(
          padding: const EdgeInsets.all(12),
          child: TextField(
            readOnly: true,
            onTap: () => showSearch(context: context, delegate: Search()),
            decoration: const InputDecoration(
                hintText: 'Buscar productos',
                prefixIcon: Icon(Icons.search),
                border: OutlineInputBorder()),
          ),
        ),
        SizedBox(
          height: 150,
          child: PageView(controller: PageController(viewportFraction: .92), children: [
            _banner('Ofertas de la semana', Colors.orange),
            _banner('Envío gratis desde \$500', Colors.teal),
            _banner('Fruta fresca todos los días', Colors.green),
          ]),
        ),
        const _Title('Categorías'),
        SizedBox(
          height: 96,
          child: ListView(
            scrollDirection: Axis.horizontal,
            padding: const EdgeInsets.symmetric(horizontal: 8),
            children: [
              for (final d in departments)
                InkWell(
                  onTap: () => Navigator.push(context,
                      MaterialPageRoute(builder: (_) => DeptPage(d))),
                  child: SizedBox(
                    width: 84,
                    child: Column(children: [
                      CircleAvatar(
                          radius: 28,
                          backgroundColor: d.color.withOpacity(.15),
                          child: Icon(d.icon, color: d.color)),
                      const SizedBox(height: 4),
                      Text(d.name,
                          maxLines: 2,
                          textAlign: TextAlign.center,
                          style: const TextStyle(fontSize: 11)),
                    ]),
                  ),
                ),
            ],
          ),
        ),
        const _Title('Destacados'),
        ProductGrid(products),
      ]);

  Widget _banner(String t, Color c) => Container(
        margin: const EdgeInsets.symmetric(horizontal: 4),
        decoration: BoxDecoration(
            color: c, borderRadius: BorderRadius.circular(16)),
        alignment: Alignment.center,
        child: Text(t,
            style: const TextStyle(
                color: Colors.white, fontSize: 22, fontWeight: FontWeight.bold)),
      );
}

class _Title extends StatelessWidget {
  final String t;
  const _Title(this.t);
  @override
  Widget build(BuildContext context) => Padding(
        padding: const EdgeInsets.fromLTRB(16, 16, 16, 8),
        child: Text(t,
            style: const TextStyle(fontSize: 18, fontWeight: FontWeight.bold)),
      );
}

class ProductGrid extends StatelessWidget {
  final List<Product> items;
  const ProductGrid(this.items, {super.key});
  @override
  Widget build(BuildContext context) => GridView.count(
        crossAxisCount: 2,
        shrinkWrap: true,
        physics: const NeverScrollableScrollPhysics(),
        childAspectRatio: .78,
        padding: const EdgeInsets.all(8),
        children: [for (final p in items) ProductCard(p)],
      );
}

class ProductCard extends StatelessWidget {
  final Product p;
  const ProductCard(this.p, {super.key});
  @override
  Widget build(BuildContext context) {
    final s = Scope.of(context);
    final fav = s.favorites.contains(p.id);
    return Card(
      child: InkWell(
        onTap: () => Navigator.push(
            context, MaterialPageRoute(builder: (_) => ProductPage(p))),
        child: Padding(
          padding: const EdgeInsets.all(8),
          child: Column(crossAxisAlignment: CrossAxisAlignment.start, children: [
            Align(
                alignment: Alignment.topRight,
                child: GestureDetector(
                    onTap: () => s.toggleFav(p),
                    child: Icon(fav ? Icons.favorite : Icons.favorite_border,
                        color: brand))),
            Expanded(child: Center(child: Icon(p.icon, size: 56, color: Colors.black38))),
            Text(p.name, maxLines: 2, overflow: TextOverflow.ellipsis),
            const SizedBox(height: 4),
            Row(children: [
              Text('\$${p.price.toStringAsFixed(2)}',
                  style: const TextStyle(fontWeight: FontWeight.bold)),
              const Spacer(),
              IconButton.filled(
                  style: IconButton.styleFrom(backgroundColor: brand),
                  onPressed: () {
                    s.add(p);
                    ScaffoldMessenger.of(context).showSnackBar(SnackBar(
                        duration: const Duration(milliseconds: 800),
                        content: Text('${p.name} agregado')));
                  },
                  icon: const Icon(Icons.add)),
            ]),
          ]),
        ),
      ),
    );
  }
}

class Departments extends StatelessWidget {
  const Departments({super.key});
  @override
  Widget build(BuildContext context) => ListView(children: [
        for (final d in departments)
          ListTile(
            leading: CircleAvatar(
                backgroundColor: d.color.withOpacity(.15),
                child: Icon(d.icon, color: d.color)),
            title: Text(d.name),
            trailing: const Icon(Icons.chevron_right),
            onTap: () => Navigator.push(
                context, MaterialPageRoute(builder: (_) => DeptPage(d))),
          ),
      ]);
}

class DeptPage extends StatelessWidget {
  final Department d;
  const DeptPage(this.d, {super.key});
  @override
  Widget build(BuildContext context) => Scaffold(
        appBar: AppBar(title: Text(d.name)),
        body: ListView(children: [
          ProductGrid(products.where((p) => p.department == d.name).toList())
        ]),
      );
}

class ProductPage extends StatelessWidget {
  final Product p;
  const ProductPage(this.p, {super.key});
  @override
  Widget build(BuildContext context) {
    final s = Scope.of(context);
    return Scaffold(
      appBar: AppBar(title: Text(p.name)),
      body: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(crossAxisAlignment: CrossAxisAlignment.start, children: [
          Center(child: Icon(p.icon, size: 160, color: Colors.black38)),
          Text(p.name, style: const TextStyle(fontSize: 22, fontWeight: FontWeight.bold)),
          Text(p.department, style: const TextStyle(color: Colors.black54)),
          const SizedBox(height: 8),
          Text('\$${p.price.toStringAsFixed(2)}',
              style: const TextStyle(fontSize: 24, color: brand, fontWeight: FontWeight.bold)),
          const Spacer(),
          FilledButton.icon(
            style: FilledButton.styleFrom(
                backgroundColor: brand, minimumSize: const Size.fromHeight(48)),
            onPressed: () { s.add(p); Navigator.pop(context); },
            icon: const Icon(Icons.add_shopping_cart),
            label: const Text('Agregar al carrito'),
          ),
        ]),
      ),
    );
  }
}

class Search extends SearchDelegate<void> {
  @override
  List<Widget> buildActions(BuildContext c) =>
      [IconButton(icon: const Icon(Icons.clear), onPressed: () => query = '')];
  @override
  Widget buildLeading(BuildContext c) =>
      IconButton(icon: const Icon(Icons.arrow_back), onPressed: () => close(c, null));
  @override
  Widget buildResults(BuildContext c) => _list(c);
  @override
  Widget buildSuggestions(BuildContext c) => _list(c);
  Widget _list(BuildContext c) {
    final r = products
        .where((p) => p.name.toLowerCase().contains(query.toLowerCase()))
        .toList();
    return ListView(children: [
      for (final p in r)
        ListTile(
          leading: Icon(p.icon),
          title: Text(p.name),
          subtitle: Text('\$${p.price.toStringAsFixed(2)}'),
          onTap: () => Navigator.push(
              c, MaterialPageRoute(builder: (_) => ProductPage(p))),
        )
    ]);
  }
}

class Favorites extends StatelessWidget {
  const Favorites({super.key});
  @override
  Widget build(BuildContext context) {
    final s = Scope.of(context);
    final favs = products.where((p) => s.favorites.contains(p.id)).toList();
    if (favs.isEmpty) return const Center(child: Text('Aún no tienes favoritos'));
    return ListView(children: [ProductGrid(favs)]);
  }
}

class Cart extends StatelessWidget {
  const Cart({super.key});
  @override
  Widget build(BuildContext context) {
    final s = Scope.of(context);
    final items = products.where((p) => s.cart.containsKey(p.id)).toList();
    return Scaffold(
      appBar: AppBar(title: const Text('Carrito')),
      body: items.isEmpty
          ? const Center(child: Text('Tu carrito está vacío'))
          : ListView(children: [
              for (final p in items)
                ListTile(
                  leading: Icon(p.icon),
                  title: Text(p.name),
                  subtitle: Text('\$${(p.price * s.cart[p.id]!).toStringAsFixed(2)}'),
                  trailing: Row(mainAxisSize: MainAxisSize.min, children: [
                    IconButton(icon: const Icon(Icons.remove_circle_outline), onPressed: () => s.remove(p)),
                    Text('${s.cart[p.id]}'),
                    IconButton(icon: const Icon(Icons.add_circle_outline), onPressed: () => s.add(p)),
                  ]),
                ),
            ]),
      bottomNavigationBar: items.isEmpty
          ? null
          : SafeArea(
              child: Padding(
                padding: const EdgeInsets.all(12),
                child: FilledButton(
                  style: FilledButton.styleFrom(
                      backgroundColor: brand, minimumSize: const Size.fromHeight(50)),
                  onPressed: () => Navigator.push(context,
                      MaterialPageRoute(builder: (_) => const Checkout())),
                  child: Text('Pagar \$${s.total.toStringAsFixed(2)}'),
                ),
              ),
            ),
    );
  }
}

class Checkout extends StatefulWidget {
  const Checkout({super.key});
  @override
  State<Checkout> createState() => _CheckoutState();
}

class _CheckoutState extends State<Checkout> {
  final addr = TextEditingController();
  String pay = 'Tarjeta';
  String slot = 'Hoy 18:00 - 20:00';
  @override
  Widget build(BuildContext context) {
    final s = Scope.of(context);
    return Scaffold(
      appBar: AppBar(title: const Text('Finalizar compra')),
      body: ListView(padding: const EdgeInsets.all(16), children: [
        TextField(
            controller: addr,
            decoration: const InputDecoration(
                labelText: 'Dirección de entrega', border: OutlineInputBorder())),
        const SizedBox(height: 16),
        DropdownButtonFormField<String>(
          value: slot,
          decoration: const InputDecoration(labelText: 'Horario', border: OutlineInputBorder()),
          items: const ['Hoy 18:00 - 20:00', 'Mañana 10:00 - 12:00', 'Mañana 16:00 - 18:00']
              .map((e) => DropdownMenuItem(value: e, child: Text(e))).toList(),
          onChanged: (v) => setState(() => slot = v!),
        ),
        const SizedBox(height: 16),
        for (final m in const ['Tarjeta', 'Efectivo', 'PayPal'])
          RadioListTile<String>(
              title: Text(m), value: m, groupValue: pay,
              onChanged: (v) => setState(() => pay = v!)),
        const SizedBox(height: 16),
        Text('Total: \$${s.total.toStringAsFixed(2)}',
            style: const TextStyle(fontSize: 20, fontWeight: FontWeight.bold)),
        const SizedBox(height: 16),
        FilledButton(
          style: FilledButton.styleFrom(
              backgroundColor: brand, minimumSize: const Size.fromHeight(50)),
          onPressed: () {
            s.placeOrder();
            Navigator.of(context).popUntil((r) => r.isFirst);
            ScaffoldMessenger.of(context).showSnackBar(
                const SnackBar(content: Text('¡Pedido realizado!')));
          },
          child: const Text('Confirmar pedido'),
        ),
      ]),
    );
  }
}

class Account extends StatelessWidget {
  const Account({super.key});
  @override
  Widget build(BuildContext context) {
    final s = Scope.of(context);
    return ListView(children: [
      ListTile(
        leading: const CircleAvatar(child: Icon(Icons.person)),
        title: Text(s.user ?? 'Invitado'),
        subtitle: const Text('Mi cuenta'),
      ),
      const Divider(),
      const _Title('Mis pedidos'),
      if (s.orders.isEmpty)
        const ListTile(title: Text('Sin pedidos todavía'))
      else
        for (final o in s.orders)
          ListTile(leading: const Icon(Icons.receipt_long), title: Text(o)),
      const Divider(),
      ListTile(
        leading: const Icon(Icons.logout),
        title: const Text('Cerrar sesión'),
        onTap: () {
          s.logout();
          Navigator.pushReplacement(
              context, MaterialPageRoute(builder: (_) => const Login()));
        },
      ),
    ]);
  }
}
