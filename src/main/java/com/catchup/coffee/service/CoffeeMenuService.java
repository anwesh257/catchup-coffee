// AI-Generated Code - 2025-03-27 - Claude
package com.catchup.coffee.service;

import com.catchup.coffee.model.MenuItem;
import com.catchup.coffee.model.MenuSection;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoffeeMenuService {

    /** Bundled AI-generated art under {@code src/main/resources/static/images/} (no external URLs). */
    private static String asset(String file) {
        return "/images/" + file;
    }

    private static final String IMG_HOT = asset("catchup-hot-banner.png");
    private static final String IMG_ESPRESSO = asset("catchup-espresso.png");
    private static final String IMG_CAPPUCCINO = asset("catchup-cappuccino.png");
    private static final String IMG_LATTE_ART = asset("catchup-latte.png");
    private static final String IMG_AMERICANO = asset("catchup-americano.png");
    private static final String IMG_MOCHA = asset("catchup-mocha.png");
    private static final String IMG_MACCHIATO = asset("catchup-macchiato.png");
    private static final String IMG_COLD = asset("catchup-iced.png");
    private static final String IMG_ICED = asset("catchup-iced.png");
    private static final String IMG_COLD_BREW = asset("catchup-cold-brew.png");
    private static final String IMG_NITRO = asset("catchup-nitro.png");
    private static final String IMG_CHOCOLATE = asset("catchup-chocolate.png");
    private static final String IMG_FLAVORED = asset("catchup-flavored.png");
    private static final String IMG_DESSERT = asset("catchup-dessert.png");
    private static final String IMG_FRAPPE = asset("catchup-frappe.png");

    public List<MenuSection> getHotCoffeeSections() {
        return List.of(new MenuSection(
                "Hot Coffees",
                "☕",
                IMG_HOT,
                List.of(
                        item("Espresso",
                                "Intense, concentrated shot with a caramel-colored crema; bright acidity and a lingering bittersweet finish.",
                                "Born in Italy in the early 20th century with the advent of pressure brewing, espresso became the backbone of café culture across Europe and the world.",
                                IMG_ESPRESSO),
                        item("Cappuccino",
                                "Equal parts espresso, steamed milk, and dense microfoam—warm, velvety, with a gentle coffee-forward balance.",
                                "Named after Capuchin friars’ brown robes, the modern cappuccino took shape in Italy after World War II alongside improved espresso machines.",
                                IMG_CAPPUCCINO),
                        item("Flat White",
                                "Silky steamed milk over double espresso; stronger coffee taste than a latte, less foam than a cappuccino.",
                                "Popularized in Australia and New Zealand in the 1980s, it spread globally as a ‘barista’s latte’ with tighter milk texture.",
                                IMG_LATTE_ART),
                        item("Americano",
                                "Espresso lengthened with hot water—similar strength to drip coffee but with espresso’s aromatic oils and lighter mouthfeel.",
                                "Legend ties the name to American GIs in Italy who diluted espresso to mimic the coffee back home.",
                                IMG_AMERICANO),
                        item("Latte",
                                "Espresso topped with a larger portion of steamed milk and a thin layer of foam; mild, creamy, and comforting.",
                                "The caffè latte (‘milk coffee’) is a breakfast staple in Italy; abroad it evolved into elaborate latte art.",
                                IMG_LATTE_ART),
                        item("Hazelnut Latte",
                                "Classic latte sweetened with hazelnut—nutty, toasty, and aromatic with a dessert-like warmth.",
                                "Flavored lattes rose with second-wave coffee chains in the 1990s, pairing European syrups with Italian-style milk drinks.",
                                IMG_LATTE_ART),
                        item("Caramel Latte",
                                "Rich espresso and milk layered with buttery caramel—sweet, smooth, and indulgent.",
                                "Caramel as a coffee pairing grew from confection traditions; in cafés it became a signature ‘comfort’ flavor.",
                                IMG_LATTE_ART),
                        item("Mocha",
                                "Espresso, chocolate, and steamed milk—like a liquid mocha dessert with coffee depth.",
                                "Named after Mocha, Yemen, a historic port for coffee trade; the drink blends that heritage with cocoa.",
                                IMG_MOCHA),
                        item("Macchiato",
                                "Espresso ‘stained’ with a dollop of foam or a splash of milk—bold coffee with a soft edge.",
                                "In Italy, caffè macchiato marks espresso without turning it into a large milk drink; the name means ‘stained.’",
                                IMG_MACCHIATO)
                )
        ));
    }

    public List<MenuSection> getColdCoffeeSections() {
        return List.of(
                section("Classic Cold Coffees", "🧊", IMG_COLD, List.of(
                        item("Cold Coffee (Indian Style)",
                                "Sweet, milky, often whipped or blended with instant or filter coffee—refreshing, creamy, and nostalgic.",
                                "Indian cold coffee became a café and home staple from the 1960s onward, blending British milk-coffee habits with local sweetness.",
                                IMG_ICED),
                        item("Iced Latte",
                                "Espresso and cold milk over ice—smooth, mellow, and endlessly customizable.",
                                "Iced coffee drinks spread widely in the US in the 1990s; the iced latte mirrors the hot latte for warm climates.",
                                IMG_ICED),
                        item("Iced Americano",
                                "Espresso over ice, topped with cold water—clean, crisp, and low-calorie.",
                                "The iced Americano follows the same logic as the hot version: espresso stretched for a longer, cooler sip.",
                                IMG_ICED),
                        item("Iced Cappuccino",
                                "Chilled espresso with cold-frothed or foamed milk—cappuccino’s structure adapted for ice.",
                                "A modern café invention for customers who want foam and chill in one glass.",
                                IMG_ICED),
                        item("Cold Brew Coffee",
                                "Coarse grounds steeped in cold water for 12–24 hours—low acidity, naturally sweet, and smooth.",
                                "Cold brew’s specialty-coffee boom began in the 2000s in the US, though Japanese kyōashi-style cold drip has older roots.",
                                IMG_COLD_BREW),
                        item("Nitro Cold Brew",
                                "Cold brew infused with nitrogen for a creamy mouthfeel and cascading pour—like a stout without alcohol.",
                                "Popularized by third-wave roasters in the 2010s, nitro turns cold brew into a draft-style experience.",
                                IMG_NITRO)
                )),
                section("Chocolate-Based Cold Coffees", "🍫", IMG_CHOCOLATE, List.of(
                        item("Mocha Cold Coffee",
                                "Cold coffee meets cocoa—rich, bittersweet, and dessert-like without heaviness.",
                                "The café mocha unites coffee’s Ethiopian/Yemeni story with chocolate from Mesoamerica—global flavors in one cup.",
                                IMG_MOCHA),
                        item("Chocolate Cold Coffee",
                                "Milk, chocolate syrup or powder, and coffee over ice—sweet, familiar, and crowd-pleasing.",
                                "Evolved from iced mochas and milkshakes as chains standardized recipes worldwide.",
                                IMG_CHOCOLATE),
                        item("Dark Chocolate Cold Coffee",
                                "Deeper cocoa notes with less sugar—bittersweet balance against coffee’s roast.",
                                "Reflects modern taste for higher-cacao chocolate paired with specialty espresso.",
                                IMG_CHOCOLATE),
                        item("Chocolate Frappe",
                                "Blended ice, coffee, chocolate, and milk—thick, frosty, and spoonable foam.",
                                "The frappe name comes from Greek shaken iced coffee; blended chocolate versions followed global café menus.",
                                IMG_FRAPPE),
                        item("Chocolate Cold Brew",
                                "Slow-steeped cold brew with chocolate—smooth, low-acid base with cocoa richness.",
                                "A newer specialty twist combining cold brew’s clarity with mocha indulgence.",
                                IMG_COLD_BREW)
                )),
                section("Flavored Cold Coffees", "🍯", IMG_FLAVORED, List.of(
                        item("Caramel Cold Coffee",
                                "Buttery caramel with cold coffee and milk—sweet, sticky-sweet aroma, smooth finish.",
                                "Caramel syrup in cold drinks mirrors the flavored latte trend, optimized for ice and straws.",
                                IMG_FLAVORED),
                        item("Hazelnut Cold Coffee",
                                "Nutty syrup rounds out cold coffee—aromatic and slightly toasted.",
                                "Hazelnut flavoring became a café classic in Europe and the US through commercial syrups.",
                                IMG_FLAVORED),
                        item("Vanilla Cold Coffee",
                                "Soft, floral vanilla lifts coffee without overpowering—versatile and calming.",
                                "Vanilla has flavored coffee since colonial trade linked Madagascar and Mexico to roasting houses.",
                                IMG_FLAVORED),
                        item("Butterscotch Cold Coffee",
                                "Brown sugar and butter notes—warm-tasting even when served ice-cold.",
                                "A confection-inspired profile popular in blended and iced seasonal menus.",
                                IMG_FLAVORED),
                        item("Irish Cold Coffee",
                                "Coffee with Irish cream flavor (often non-alcoholic in cafés)—creamy, whiskey-nuanced, dessert-forward.",
                                "Nods to Irish coffee (1950s) but as a cold, café-safe treat.",
                                IMG_FLAVORED)
                )),
                section("Dessert-Style Cold Coffees", "🍪", IMG_DESSERT, List.of(
                        item("Oreo Cold Coffee",
                                "Cookie crumbles and cream flavor swirled through cold coffee—textural and playful.",
                                "Inspired by cookies-and-cream milkshakes, adapted for coffee-forward menus.",
                                IMG_DESSERT),
                        item("KitKat Cold Coffee",
                                "Wafer and chocolate notes blended into iced coffee—crunchy bits optional.",
                                "Brand-inspired dessert drinks became common as cafés competed on Instagram-worthy cups.",
                                IMG_DESSERT),
                        item("Brownie Cold Coffee",
                                "Fudgy chocolate and coffee—like a brownie in liquid form.",
                                "Extends the mocha family into full dessert territory.",
                                IMG_DESSERT),
                        item("Nutella Cold Coffee",
                                "Hazelnut-cocoa spread meets cold milk and espresso—European comfort in a glass.",
                                "Nutella’s post-war Italian popularity made it a natural pairing with espresso culture.",
                                IMG_DESSERT),
                        item("Ferrero Rocher Cold Coffee",
                                "Hazelnut, chocolate, and wafer cues in a cold coffee—luxury candy flavors in beverage form.",
                                "Named after the famous confection; cafés recreate the profile with syrups and garnishes.",
                                IMG_DESSERT)
                )),
                section("Blended / Frappe Style", "🧊", IMG_FRAPPE, List.of(
                        item("Classic Frappe",
                                "Shaken or blended iced coffee, often sweet and frothy—Greek tradition meets global recipes.",
                                "The Greek frappé was invented around 1957 with instant coffee; today ‘frappe’ often means any blended iced coffee.",
                                IMG_FRAPPE),
                        item("Coffee Milkshake",
                                "Ice cream, milk, and espresso—thick, nostalgic, and indulgent.",
                                "Milkshakes date to early 1900s America; adding espresso created the adult coffee-shop variant.",
                                IMG_FRAPPE),
                        item("Ice Cream Cold Coffee",
                                "Cold coffee with a scoop melting in—temperature contrast and extra creaminess.",
                                "Popular in Indian and Southeast Asian cafés as a treat drink.",
                                IMG_FRAPPE),
                        item("Thick Cold Coffee",
                                "Extra dairy or ice cream base for spoon-thick texture—filling and dessert-like.",
                                "Regional ‘thick shake’ styles influenced coffee versions for hearty servings.",
                                IMG_FRAPPE),
                        item("Whipped Cold Coffee",
                                "Dalgona-style or whipped topping over milk—visual drama and sweet foam.",
                                "2020’s dalgona trend revived interest in whipped instant coffee atop cold milk.",
                                IMG_FRAPPE)
                ))
        );
    }

    private static MenuSection section(String title, String emoji, String categoryImageUrl, List<MenuItem> items) {
        return new MenuSection(title, emoji, categoryImageUrl, items);
    }

    private static MenuItem item(String name, String taste, String history, String imageUrl) {
        return new MenuItem(name, taste, history, imageUrl);
    }
}
