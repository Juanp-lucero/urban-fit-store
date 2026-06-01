package com.tiendaropa.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.tiendaropa.model.Camisa;
import com.tiendaropa.model.Gorra;
import com.tiendaropa.model.Hoodie;
import com.tiendaropa.repository.ProductoRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(
            ProductoRepository repository
    ) {

        return args -> {

            if (repository.count() == 0) {

                // ==========================
                // PRODUCTOS HOMBRE
                // ==========================

                Hoodie h1 = new Hoodie();
                h1.setNombre("Hoodie Essentials Negra");
                h1.setPrecio(180000);
                h1.setStock(8);
                h1.setTalla("L");
                h1.setGenero("HOMBRE");
                h1.setTieneCapucha(true);
                h1.setImagenUrl(
                    "https://images.unsplash.com/photo-1503342217505-b0a15ec3261c?w=800"
                );
                repository.save(h1);

                Camisa c1 = new Camisa();
                c1.setNombre("Camisa Oversize Blanca");
                c1.setPrecio(90000);
                c1.setStock(12);
                c1.setTalla("XL");
                c1.setGenero("HOMBRE");
                c1.setTipoManga("Corta");
                c1.setImagenUrl(
                    "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=800"
                );
                repository.save(c1);

                Gorra g1 = new Gorra();
                g1.setNombre("Gorra Chicago Bulls");
                g1.setPrecio(70000);
                g1.setStock(10);
                g1.setTalla("Única");
                g1.setGenero("HOMBRE");
                g1.setTipoCierre("Snapback");
                g1.setImagenUrl(
                    "https://images.unsplash.com/photo-1588850561407-ed78c282e89b?w=800"
                );
                repository.save(g1);

                Camisa c2 = new Camisa();
                c2.setNombre("Camiseta Street Black");
                c2.setPrecio(85000);
                c2.setStock(15);
                c2.setTalla("L");
                c2.setGenero("HOMBRE");
                c2.setTipoManga("Corta");
                c2.setImagenUrl(
                    "https://images.unsplash.com/photo-1512436991641-6745cdb1723f?w=800"
                );
                repository.save(c2);

                // ==========================
                // PRODUCTOS MUJER
                // ==========================

                Hoodie h2 = new Hoodie();
                h2.setNombre("Hoodie Oversize Rosa");
                h2.setPrecio(160000);
                h2.setStock(10);
                h2.setTalla("M");
                h2.setGenero("MUJER");
                h2.setTieneCapucha(true);
                h2.setImagenUrl(
                    "https://images.unsplash.com/photo-1483985988355-763728e1935b?w=800"
                );
                repository.save(h2);

                Camisa c3 = new Camisa();
                c3.setNombre("Baby Tee Negra");
                c3.setPrecio(65000);
                c3.setStock(15);
                c3.setTalla("S");
                c3.setGenero("MUJER");
                c3.setTipoManga("Corta");
                c3.setImagenUrl(
                    "https://images.unsplash.com/photo-1487412720507-e7ab37603c6f?w=800"
                );
                repository.save(c3);

                Gorra g2 = new Gorra();
                g2.setNombre("Gorra Beige Urban");
                g2.setPrecio(55000);
                g2.setStock(9);
                g2.setTalla("Única");
                g2.setGenero("MUJER");
                g2.setTipoCierre("Snapback");
                g2.setImagenUrl(
                    "https://images.unsplash.com/photo-1521369909029-2afed882baee?w=800"
                );
                repository.save(g2);

                Camisa c4 = new Camisa();
                c4.setNombre("Crop Top Street");
                c4.setPrecio(78000);
                c4.setStock(14);
                c4.setTalla("M");
                c4.setGenero("MUJER");
                c4.setTipoManga("Corta");
                c4.setImagenUrl(
                    "https://images.unsplash.com/photo-1496747611176-843222e1e57c?w=800"
                );
                repository.save(c4);
            }
        };
    }
}