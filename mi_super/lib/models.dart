import 'package:flutter/material.dart';

class Product {
  final String id, name, department;
  final double price;
  final IconData icon;
  const Product(this.id, this.name, this.department, this.price, this.icon);
}

class Department {
  final String name;
  final IconData icon;
  final Color color;
  const Department(this.name, this.icon, this.color);
}

const departments = [
  Department('Frutas y verduras', Icons.eco, Color(0xFF4CAF50)),
  Department('Carnes', Icons.set_meal, Color(0xFFE53935)),
  Department('Lácteos', Icons.egg_alt, Color(0xFF42A5F5)),
  Department('Panadería', Icons.bakery_dining, Color(0xFFFFA726)),
  Department('Bebidas', Icons.local_drink, Color(0xFF26C6DA)),
  Department('Limpieza', Icons.cleaning_services, Color(0xFF7E57C2)),
  Department('Farmacia', Icons.medical_services, Color(0xFFEC407A)),
  Department('Hogar', Icons.chair, Color(0xFF8D6E63)),
];

const products = [
  Product('1', 'Manzana roja 1 kg', 'Frutas y verduras', 42.9, Icons.apple),
  Product('2', 'Plátano 1 kg', 'Frutas y verduras', 24.5, Icons.eco),
  Product('3', 'Aguacate 1 kg', 'Frutas y verduras', 69.0, Icons.eco),
  Product('4', 'Bistec de res 500 g', 'Carnes', 112.0, Icons.set_meal),
  Product('5', 'Pechuga de pollo 1 kg', 'Carnes', 98.5, Icons.set_meal),
  Product('6', 'Leche entera 1 L', 'Lácteos', 27.9, Icons.egg_alt),
  Product('7', 'Queso panela 400 g', 'Lácteos', 64.0, Icons.egg_alt),
  Product('8', 'Pan de caja', 'Panadería', 38.0, Icons.bakery_dining),
  Product('9', 'Conchas 6 pzas', 'Panadería', 45.0, Icons.bakery_dining),
  Product('10', 'Agua mineral 600 ml', 'Bebidas', 14.0, Icons.local_drink),
  Product('11', 'Jugo de naranja 1 L', 'Bebidas', 35.0, Icons.local_drink),
  Product('12', 'Detergente 2 kg', 'Limpieza', 89.0, Icons.cleaning_services),
  Product('13', 'Paracetamol 500 mg', 'Farmacia', 32.0, Icons.medical_services),
  Product('14', 'Foco LED 9 W', 'Hogar', 49.0, Icons.lightbulb),
];
