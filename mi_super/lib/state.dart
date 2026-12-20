import 'package:flutter/widgets.dart';
import 'package:flutter/foundation.dart';
import 'models.dart';

class AppState extends ChangeNotifier {
  final Map<String, int> cart = {};
  final Set<String> favorites = {};
  final List<String> orders = [];
  String? user;

  int get cartCount => cart.values.fold(0, (a, b) => a + b);
  double get total => cart.entries.fold(0.0, (s, e) =>
      s + products.firstWhere((p) => p.id == e.key).price * e.value);

  void add(Product p) { cart[p.id] = (cart[p.id] ?? 0) + 1; notifyListeners(); }
  void remove(Product p) {
    final n = (cart[p.id] ?? 0) - 1;
    if (n <= 0) { cart.remove(p.id); } else { cart[p.id] = n; }
    notifyListeners();
  }
  void toggleFav(Product p) {
    if (!favorites.add(p.id)) favorites.remove(p.id);
    notifyListeners();
  }
  void login(String name) { user = name; notifyListeners(); }
  void logout() { user = null; notifyListeners(); }
  void placeOrder() {
    orders.insert(0, 'Pedido #${1000 + orders.length + 1} · \$${total.toStringAsFixed(2)}');
    cart.clear();
    notifyListeners();
  }
}

class Scope extends InheritedNotifier<AppState> {
  const Scope({super.key, required AppState state, required super.child})
      : super(notifier: state);
  static AppState of(BuildContext c) =>
      c.dependOnInheritedWidgetOfExactType<Scope>()!.notifier!;
}
