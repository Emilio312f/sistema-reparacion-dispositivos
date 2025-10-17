import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
    providedIn: 'root'
})
export class NavigationService {
    private currentSectionSubject = new BehaviorSubject<string>('inicio');
    public currentSection$ = this.currentSectionSubject.asObservable();

    constructor() { }

    setCurrentSection(section: string): void {
        this.currentSectionSubject.next(section);
    }

    getCurrentSection(): string {
        return this.currentSectionSubject.value;
    }

    scrollToSection(sectionId: string): void {
        // Actualizar la sección actual
        this.setCurrentSection(sectionId);

        if (sectionId === 'inicio') {
            // Scroll al top de la página
            window.scrollTo({
                top: 0,
                behavior: 'smooth'
            });
            return;
        }

        // Buscar el elemento por ID
        const element = document.getElementById(sectionId);
        if (element) {
            // Obtener la altura del header para el offset
            const header = document.querySelector('.tech-header') as HTMLElement;
            const headerHeight = header ? header.offsetHeight : 60;

            // Calcular la posición con offset del header
            const elementPosition = element.offsetTop - headerHeight - 20; // 20px de margen adicional

            window.scrollTo({
                top: elementPosition,
                behavior: 'smooth'
            });
        }
    }

    // Detectar qué sección está visible actualmente
    detectCurrentSection(): void {
        const sections = ['inicio', 'servicios', 'como-funciona', 'testimonios', 'contacto'];
        const header = document.querySelector('.tech-header') as HTMLElement;
        const headerHeight = header ? header.offsetHeight : 60;
        const scrollPosition = window.scrollY + headerHeight + 100; // 100px de tolerancia

        // Si estamos cerca del top, mostrar inicio
        if (window.scrollY < 100) {
            this.setCurrentSection('inicio');
            return;
        }

        // Revisar cada sección
        for (let i = sections.length - 1; i >= 0; i--) {
            const sectionId = sections[i];
            if (sectionId === 'inicio') continue;

            const element = document.getElementById(sectionId);
            if (element && scrollPosition >= element.offsetTop) {
                this.setCurrentSection(sectionId);
                return;
            }
        }
    }
}