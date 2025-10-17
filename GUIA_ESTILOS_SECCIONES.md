# 🎨 Guía de Estilos para Secciones de Landing Page

Esta guía te ayudará a aplicar estilos consistentes en todas las secciones de tu landing page.

## 📋 Índice
1. [Estructura Base de una Sección](#estructura-base)
2. [Patrones de Color](#patrones-de-color)
3. [Componentes Comunes](#componentes-comunes)
4. [Ejemplos de Implementación](#ejemplos)

---

## Estructura Base de una Sección

### HTML Básico
```html
<section id="nombre-seccion" class="nombre-section">
    <div class="container">
        <!-- Header de la sección -->
        <div class="section-header text-center">
            <div class="section-badge">
                <i class="bi bi-icono-apropiado"></i>
                <span>Título del Badge</span>
            </div>
            <h2 class="section-title">Título Principal</h2>
            <p class="section-description">
                Descripción de la sección
            </p>
        </div>

        <!-- Contenido de la sección -->
        <div class="row">
            <!-- Tu contenido aquí -->
        </div>
    </div>
</section>
```

### SCSS Básico
```scss
.nombre-section {
    padding: 4rem 0; // Espaciado estándar
    background: #0a1929; // O usar gradiente
    color: white;

    .section-header {
        margin-bottom: 3rem;

        .section-badge {
            display: inline-flex;
            align-items: center;
            gap: 0.5rem;
            background: rgba(0, 229, 255, 0.1);
            color: $tech-bright;
            padding: 0.5rem 1rem;
            border-radius: 20px;
            font-size: 0.85rem;
            font-weight: 600;
            margin-bottom: 1rem;

            i {
                font-size: 1rem;
            }
        }

        .section-title {
            font-size: 2.5rem;
            font-weight: 700;
            margin-bottom: 1rem;
            color: white;
        }

        .section-description {
            font-size: 1.1rem;
            color: rgba(255, 255, 255, 0.8);
            max-width: 600px;
            margin: 0 auto;
        }
    }
}
```

---

## Patrones de Color

### Variables de Color Disponibles
```scss
$tech-primary: #0d47a1;      // Azul primario
$tech-secondary: #1565c0;    // Azul secundario
$tech-accent: #00bcd4;       // Cian acento
$tech-dark: #0a2142;         // Azul oscuro
$tech-bright: #00e5ff;       // Cian brillante
$tech-success: #00c853;      // Verde
$tech-warning: #ff9800;      // Naranja
```

### Fondos Alternados (para diferentes secciones)
```scss
// Opción 1: Color sólido
background: #0a1929;

// Opción 2: Gradiente oscuro
background: linear-gradient(135deg, $tech-dark 0%, #0a1929 100%);

// Opción 3: Gradiente con primario
background: linear-gradient(135deg, #0a2142 0%, #1565c0 100%);

// Opción 4: Gradiente brillante (para CTAs)
background: linear-gradient(135deg, $tech-secondary 0%, $tech-primary 100%);
```

---

## Componentes Comunes

### 1. Cards (Tarjetas)
```scss
.card-component {
    background: rgba(255, 255, 255, 0.03);
    border: 1px solid rgba(0, 229, 255, 0.1);
    border-radius: 12px;
    padding: 2rem;
    height: 100%;
    transition: all 0.3s ease;

    &:hover {
        transform: translateY(-4px);
        background: rgba(255, 255, 255, 0.05);
        border-color: rgba(0, 229, 255, 0.2);
        box-shadow: 0 8px 24px rgba(0, 0, 0, 0.2);
    }

    .card-icon {
        width: 60px;
        height: 60px;
        background: linear-gradient(135deg, $tech-bright, $tech-secondary);
        border-radius: 12px;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-bottom: 1.5rem;

        i {
            font-size: 1.5rem;
            color: white;
        }
    }

    .card-title {
        font-size: 1.25rem;
        font-weight: 700;
        color: white;
        margin-bottom: 1rem;
    }

    .card-description {
        color: rgba(255, 255, 255, 0.8);
        margin-bottom: 1.5rem;
    }
}
```

### 2. Badges/Tags
```scss
.tag-component {
    display: inline-block;
    background: rgba(0, 229, 255, 0.1);
    color: $tech-bright;
    padding: 0.25rem 0.75rem;
    border-radius: 12px;
    font-size: 0.8rem;
    margin: 0.25rem 0.5rem 0.25rem 0;
}
```

### 3. Botones
```scss
// Botón primario
.btn-primary-tech {
    background: linear-gradient(135deg, $tech-bright, $tech-secondary);
    color: white;
    padding: 0.75rem 1.5rem;
    border-radius: 8px;
    border: none;
    font-weight: 600;
    transition: all 0.3s ease;
    box-shadow: 0 2px 8px rgba(0, 229, 255, 0.2);

    &:hover {
        transform: translateY(-2px);
        box-shadow: 0 4px 12px rgba(0, 229, 255, 0.3);
    }
}

// Botón outline
.btn-outline-tech {
    background: transparent;
    color: rgba(255, 255, 255, 0.9);
    padding: 0.75rem 1.5rem;
    border: 2px solid rgba(0, 229, 255, 0.3);
    border-radius: 8px;
    font-weight: 600;
    transition: all 0.3s ease;

    &:hover {
        background: rgba(0, 229, 255, 0.1);
        color: white;
        border-color: rgba(0, 229, 255, 0.5);
        transform: translateY(-2px);
    }
}
```

### 4. Iconos Decorativos
```scss
.icon-wrapper {
    width: 50px;
    height: 50px;
    background: linear-gradient(135deg, $tech-bright, $tech-secondary);
    border-radius: 10px;
    display: flex;
    align-items: center;
    justify-content: center;
    flex-shrink: 0;

    i {
        font-size: 1.2rem;
        color: white;
    }
}
```

---

## Ejemplos de Implementación

### Ejemplo 1: Sección de Servicios con Cards

#### HTML
```html
<section id="servicios" class="services-section">
    <div class="container">
        <div class="section-header text-center">
            <div class="section-badge">
                <i class="bi bi-gear-wide-connected"></i>
                <span>Nuestros Servicios</span>
            </div>
            <h2 class="section-title">Servicios Técnicos Especializados</h2>
            <p class="section-description">
                Descripción de tus servicios
            </p>
        </div>

        <div class="row g-4">
            <div class="col-lg-4 col-md-6">
                <div class="service-card">
                    <div class="service-icon">
                        <i class="bi bi-laptop"></i>
                    </div>
                    <h4 class="service-title">Nombre del Servicio</h4>
                    <p class="service-description">Descripción del servicio</p>
                    <div class="service-features">
                        <span class="feature-tag">Tag 1</span>
                        <span class="feature-tag">Tag 2</span>
                    </div>
                </div>
            </div>
        </div>
    </div>
</section>
```

#### SCSS
```scss
.services-section {
    padding: 4rem 0;
    background: #0a1929;
    color: white;

    // Estilos del section-header aquí...

    .service-card {
        background: rgba(255, 255, 255, 0.03);
        border: 1px solid rgba(0, 229, 255, 0.1);
        border-radius: 12px;
        padding: 2rem;
        height: 100%;
        transition: all 0.3s ease;

        &:hover {
            transform: translateY(-4px);
            background: rgba(255, 255, 255, 0.05);
            border-color: rgba(0, 229, 255, 0.2);
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.2);
        }

        .service-icon {
            width: 60px;
            height: 60px;
            background: linear-gradient(135deg, $tech-bright, $tech-secondary);
            border-radius: 12px;
            display: flex;
            align-items: center;
            justify-content: center;
            margin-bottom: 1.5rem;

            i {
                font-size: 1.5rem;
                color: white;
            }
        }

        .service-title {
            font-size: 1.25rem;
            font-weight: 700;
            color: white;
            margin-bottom: 1rem;
        }

        .service-description {
            color: rgba(255, 255, 255, 0.8);
            margin-bottom: 1.5rem;
        }

        .feature-tag {
            display: inline-block;
            background: rgba(0, 229, 255, 0.1);
            color: $tech-bright;
            padding: 0.25rem 0.75rem;
            border-radius: 12px;
            font-size: 0.8rem;
            margin: 0.25rem 0.5rem 0.25rem 0;
        }
    }
}
```

### Ejemplo 2: Sección con Lista de Características

#### HTML
```html
<section class="features-section">
    <div class="container">
        <div class="row align-items-center">
            <div class="col-lg-6">
                <!-- Contenido visual aquí -->
            </div>
            <div class="col-lg-6">
                <div class="section-badge">
                    <i class="bi bi-lightning-charge"></i>
                    <span>Características</span>
                </div>
                <h2 class="section-title">¿Por Qué Elegirnos?</h2>
                <p class="section-description">Descripción</p>

                <div class="features-list">
                    <div class="feature-item">
                        <div class="feature-icon">
                            <i class="bi bi-check2-circle"></i>
                        </div>
                        <div class="feature-info">
                            <h5>Título de la Característica</h5>
                            <p>Descripción de la característica</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</section>
```

#### SCSS
```scss
.features-list {
    .feature-item {
        display: flex;
        align-items: flex-start;
        gap: 1rem;
        margin-bottom: 2rem;

        .feature-icon {
            width: 50px;
            height: 50px;
            background: linear-gradient(135deg, $tech-bright, $tech-secondary);
            border-radius: 10px;
            display: flex;
            align-items: center;
            justify-content: center;
            flex-shrink: 0;

            i {
                font-size: 1.2rem;
                color: white;
            }
        }

        .feature-info {
            h5 {
                color: white;
                font-weight: 600;
                margin-bottom: 0.5rem;
            }

            p {
                color: rgba(255, 255, 255, 0.7);
                margin: 0;
            }
        }
    }
}
```

### Ejemplo 3: Timeline/Proceso

#### HTML
```html
<section id="como-funciona" class="how-it-works-section">
    <div class="container">
        <div class="section-header text-center">
            <div class="section-badge">
                <i class="bi bi-lightbulb"></i>
                <span>Proceso Simple</span>
            </div>
            <h2 class="section-title">¿Cómo Funciona?</h2>
            <p class="section-description">Descripción del proceso</p>
        </div>

        <div class="process-timeline">
            <div class="timeline-container">
                <div class="process-step">
                    <div class="step-number">1</div>
                    <div class="step-icon">
                        <i class="bi bi-person-plus"></i>
                    </div>
                    <h4 class="step-title">Paso 1</h4>
                    <p class="step-description">Descripción del paso</p>
                </div>
            </div>
        </div>
    </div>
</section>
```

#### SCSS
```scss
.process-timeline {
    .timeline-container {
        display: flex;
        flex-wrap: wrap;
        gap: 2rem;
        justify-content: center;

        .process-step {
            background: rgba(255, 255, 255, 0.03);
            border: 1px solid rgba(0, 229, 255, 0.1);
            border-radius: 12px;
            padding: 2rem;
            text-align: center;
            max-width: 280px;
            flex: 1;
            position: relative;

            .step-number {
                position: absolute;
                top: -15px;
                left: 50%;
                transform: translateX(-50%);
                background: linear-gradient(135deg, $tech-bright, $tech-secondary);
                color: white;
                width: 30px;
                height: 30px;
                border-radius: 50%;
                display: flex;
                align-items: center;
                justify-content: center;
                font-weight: 700;
                font-size: 0.9rem;
            }

            .step-icon {
                width: 60px;
                height: 60px;
                background: rgba(0, 229, 255, 0.1);
                border-radius: 12px;
                display: flex;
                align-items: center;
                justify-content: center;
                margin: 1rem auto;

                i {
                    font-size: 1.5rem;
                    color: $tech-bright;
                }
            }

            .step-title {
                color: white;
                font-weight: 600;
                margin-bottom: 1rem;
            }

            .step-description {
                color: rgba(255, 255, 255, 0.7);
                font-size: 0.9rem;
            }
        }
    }
}
```

---

## 📱 Responsive Design

### Media Queries Estándar
```scss
// Tablets y menores
@media (max-width: 768px) {
    .nombre-section {
        padding: 3rem 0; // Reducir padding

        .section-header {
            margin-bottom: 2rem;

            .section-title {
                font-size: 2rem; // Reducir tamaño de título
            }

            .section-description {
                font-size: 1rem;
            }
        }
    }
}

// Móviles
@media (max-width: 480px) {
    .nombre-section {
        padding: 2rem 0;

        .section-title {
            font-size: 1.6rem;
        }
    }
}
```

---

## 🎯 Checklist para Nueva Sección

- [ ] Definir padding de la sección (`4rem 0`)
- [ ] Establecer color de fondo (sólido o gradiente alternado)
- [ ] Agregar `section-header` con badge, título y descripción
- [ ] Aplicar estilos de cards/componentes según el contenido
- [ ] Agregar efectos hover a elementos interactivos
- [ ] Implementar responsive design (reducir padding y tamaños en móvil)
- [ ] Verificar contraste de colores (usar rgba para transparencias)
- [ ] Agregar transiciones suaves (`transition: all 0.3s ease`)

---

## 💡 Tips Adicionales

1. **Consistencia en Colores**: Alterna entre fondos oscuros sólidos y gradientes para crear variedad visual
2. **Espaciado**: Usa `4rem` para secciones desktop, `3rem` para tablet, `2rem` para móvil
3. **Iconos**: Usa Bootstrap Icons con tamaño base de `1.5rem` en componentes principales
4. **Bordes**: Usa `rgba(0, 229, 255, 0.1)` para bordes sutiles que se destacan al hover
5. **Sombras**: Aplica box-shadow en hover para feedback visual
6. **Transiciones**: Siempre incluye `transition: all 0.3s ease` para animaciones suaves

---

¡Con esta guía puedes crear secciones consistentes y profesionales en tu landing page! 🚀
