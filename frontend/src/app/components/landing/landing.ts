import { Component, OnInit, OnDestroy, AfterViewInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Header } from '../shared/header/header';
import { NavigationService } from '../../services/navigation.service';
import AOS from 'aos';

@Component({
  selector: 'app-landing',
  imports: [CommonModule, RouterLink, Header],
  templateUrl: './landing.html',
  styleUrl: './landing.scss'
})
export class Landing implements OnInit, AfterViewInit, OnDestroy {

  // Estadísticas del hero
  stats = [
    { number: '10,000+', label: 'Clientes Satisfechos' },
    { number: '2,500+', label: 'Técnicos Verificados' },
    { number: '50,000+', label: 'Servicios Completados' },
    { number: '4.9/5', label: 'Calificación Promedio' }
  ];

  // Showcase de tecnologías
  techShowcase = [
    { icon: 'bi bi-cpu-fill', title: 'Hardware' },
    { icon: 'bi bi-code-slash', title: 'Software' },
    { icon: 'bi bi-wifi', title: 'Redes' },
    { icon: 'bi bi-phone', title: 'Móviles' },
    { icon: 'bi bi-display', title: 'Sistemas' },
    { icon: 'bi bi-shield-check', title: 'Seguridad' }
  ];

  // Servicios técnicos
  services = [
    {
      icon: 'bi bi-laptop',
      title: 'Reparación de Computadoras',
      description: 'Diagnóstico y reparación de laptops, computadoras de escritorio y componentes hardware.',
      features: ['Diagnóstico Gratis', 'Reparación Rápida', 'Garantía 6 Meses']
    },
    {
      icon: 'bi bi-phone',
      title: 'Servicios Móviles',
      description: 'Reparación de smartphones, tablets y dispositivos móviles de todas las marcas.',
      features: ['Pantallas', 'Baterías', 'Software']
    },
    {
      icon: 'bi bi-wifi',
      title: 'Redes y Conectividad',
      description: 'Instalación y configuración de redes domésticas y empresariales.',
      features: ['WiFi', 'Cableado', 'Configuración']
    },
    {
      icon: 'bi bi-tv',
      title: 'Electrodomésticos',
      description: 'Reparación de televisores, aires acondicionados y electrodomésticos inteligentes.',
      features: ['Smart TV', 'Climatización', 'IoT']
    },
    {
      icon: 'bi bi-car-front',
      title: 'Tecnología Automotriz',
      description: 'Diagnóstico y reparación de sistemas eléctricos y electrónicos vehiculares.',
      features: ['Diagnóstico', 'GPS', 'Audio']
    },
    {
      icon: 'bi bi-house-gear',
      title: 'Hogar Inteligente',
      description: 'Instalación y configuración de sistemas domóticos y casas inteligentes.',
      features: ['Automatización', 'Sensores', 'Control']
    }
  ];

  // Características de la plataforma
  features = [
    {
      icon: 'bi bi-patch-check-fill',
      title: 'Técnicos Verificados',
      description: 'Todos nuestros técnicos pasan por un riguroso proceso de verificación de credenciales y experiencia.'
    },
    {
      icon: 'bi bi-shield-fill-check',
      title: 'Servicios Garantizados',
      description: 'Ofrecemos garantía en todos los servicios realizados a través de nuestra plataforma.'
    },
    {
      icon: 'bi bi-clock-fill',
      title: 'Respuesta Rápida',
      description: 'Conectamos con técnicos disponibles en tu área en menos de 30 minutos.'
    },
    {
      icon: 'bi bi-star-fill',
      title: 'Calidad Garantizada',
      description: 'Sistema de calificaciones y reviews que asegura la calidad del servicio.'
    },
    {
      icon: 'bi bi-credit-card-fill',
      title: 'Pagos Seguros',
      description: 'Procesamiento seguro de pagos con múltiples opciones y protección al cliente.'
    },
    {
      icon: 'bi bi-headset',
      title: 'Soporte 24/7',
      description: 'Atención al cliente disponible las 24 horas para resolver cualquier inquietud.'
    }
  ];

  // Pasos del proceso
  steps = [
    {
      number: '1',
      icon: 'bi bi-person-plus-fill',
      title: 'Regístrate',
      description: 'Crea tu cuenta gratuita y describe el servicio técnico que necesitas.'
    },
    {
      number: '2',
      icon: 'bi bi-search',
      title: 'Encuentra Técnicos',
      description: 'Explora técnicos verificados en tu área y compara precios y calificaciones.'
    },
    {
      number: '3',
      icon: 'bi bi-chat-dots-fill',
      title: 'Conecta',
      description: 'Contacta directamente con el técnico y programa la cita que mejor te convenga.'
    },
    {
      number: '4',
      icon: 'bi bi-check-circle-fill',
      title: 'Servicio Completado',
      description: 'Recibe el servicio, realiza el pago seguro y califica tu experiencia.'
    }
  ];

  // Testimonios
  testimonials = [
    {
      rating: 5,
      text: 'Increíble plataforma. Encontré un técnico experto en menos de 20 minutos y solucionó mi problema de red empresarial de manera profesional.',
      name: 'Carlos Mendoza',
      role: 'Empresario',
      image: 'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=100&h=100&fit=crop&crop=face'
    },
    {
      rating: 5,
      text: 'Como técnico, TechMarket me ha permitido conectar con más clientes y hacer crecer mi negocio. La plataforma es intuitiva y confiable.',
      name: 'Ana Rodríguez',
      role: 'Técnica en Sistemas',
      image: 'https://images.unsplash.com/photo-1494790108755-2616b612b786?w=100&h=100&fit=crop&crop=face'
    },
    {
      rating: 5,
      text: 'El servicio de reparación de mi laptop fue excelente. El técnico llegó puntual, trabajo profesional y precios justos. Totalmente recomendado.',
      name: 'Miguel Torres',
      role: 'Diseñador Gráfico',
      image: 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=100&h=100&fit=crop&crop=face'
    }
  ];

  constructor(private navigationService: NavigationService) { }

  ngOnInit(): void {
    // Component initialization
  }

  ngAfterViewInit(): void {
    // Initialize AOS after view is ready
    AOS.init({
      duration: 1000,
      offset: 50,
      once: true,
      easing: 'ease-out-cubic',
      anchorPlacement: 'top-bottom',
      disable: 'mobile'
    });
  }

  ngOnDestroy(): void {
    // Cleanup AOS
    AOS.refresh();
  }

  scrollToSection(sectionId: string): void {
    this.navigationService.scrollToSection(sectionId);
  }
}
