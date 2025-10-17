import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-footer',
  imports: [CommonModule, RouterLink],
  templateUrl: './footer.html',
  styleUrl: './footer.scss'
})
export class Footer {
  currentYear = new Date().getFullYear();

  footerLinks = {
    platform: [
      { label: 'Cómo Funciona', link: '#como-funciona' },
      { label: 'Servicios', link: '#servicios' },
      { label: 'Testimonios', link: '#testimonios' },
      { label: 'Precios', link: '#' }
    ],
    support: [
      { label: 'Centro de Ayuda', link: '#' },
      { label: 'Contacto', link: '#' },
      { label: 'FAQ', link: '#' },
      { label: 'Soporte Técnico', link: '#' }
    ],
    legal: [
      { label: 'Términos de Uso', link: '#' },
      { label: 'Política de Privacidad', link: '#' },
      { label: 'Cookies', link: '#' },
      { label: 'Aviso Legal', link: '#' }
    ]
  };

  socialLinks = [
    { icon: 'bi-facebook', link: '#', name: 'Facebook' },
    { icon: 'bi-twitter', link: '#', name: 'Twitter' },
    { icon: 'bi-instagram', link: '#', name: 'Instagram' },
    { icon: 'bi-linkedin', link: '#', name: 'LinkedIn' },
    { icon: 'bi-youtube', link: '#', name: 'YouTube' }
  ];

  scrollToSection(sectionId: string): void {
    const element = document.getElementById(sectionId.replace('#', ''));
    if (element) {
      element.scrollIntoView({ behavior: 'smooth' });
    }
  }
}
