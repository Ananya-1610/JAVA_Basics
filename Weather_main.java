package com.weatherguard;

import com.google.gson.JsonObject;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Main extends JFrame {

    WeatherService api = new WeatherService();

    JComboBox<String> city =
            new JComboBox<>(api.cities().toArray(new String[0]));

    JLabel current =
            new JLabel(
                    "Select a city and click Get Weather",
                    SwingConstants.CENTER
            );

    JTextArea forecast = new JTextArea();
    JTextArea alerts = new JTextArea();


    WeatherChart chart = new WeatherChart();

    // Stores the latest weather loaded by the user
    WeatherRecord latestWeather;

    // Role selection
    JComboBox<String> roleBox = new JComboBox<>(
            new String[]{
                    "General Public",
                    "Student",
                    "Farmer",
                    "Fisherman",
                    "Defence Personnel",
                    "Emergency Volunteer",
                    "Community / Local Administration",
                    "Environmental / Space Monitoring"
            }
    );

    // Disaster selection
    JComboBox<String> disasterBox = new JComboBox<>(
            new String[]{
                    "Flood",
                    "Flash Flood",
                    "Cyclone",
                    "Thunderstorm / Lightning",
                    "Earthquake",
                    "Landslide",
                    "Extreme Heat",
                    "Drought",
                    "Tsunami",
                    "General Emergency"
            }
    );

    JTextArea guidelineArea = new JTextArea();
    JTextArea disasterArea = new JTextArea();


    public Main() {

        setTitle(
                "WeatherGuard -  Weather Forecast & Disaster Management"
        );

        setSize(1100, 750);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ---------------- TABS ----------------

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Current Weather", currentTab());
        tabs.addTab("ML Forecast", forecastTab());
        tabs.addTab("Graphs", chart);
        tabs.addTab("Disaster Alerts", alertsTab());
        tabs.addTab("Role Guidelines", roleGuidelinesTab());
        tabs.addTab("Disaster Response", disasterResponseTab());
        tabs.addTab("Helplines", helplineTab());


// Tab colours
        Color[] tabColors = {
                new Color(52, 152, 219),   // Current Weather - Blue
                new Color(46, 134, 222),   // ML Forecast - Blue
                new Color(39, 174, 96),    // Graphs - Green
                new Color(231, 76, 60),    // Disaster Alerts - Red
                new Color(142, 68, 173),   // Role Guidelines - Purple
                new Color(230, 126, 34),   // Disaster Response - Orange
                new Color(22, 160, 133)    // Helplines - Teal
        };

        tabs.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        tabs.setForeground(Color.WHITE);

        tabs.setBackground(
                new Color(44, 62, 80)
        );


        // ---------------- TOP PANEL ----------------

        JButton logout = new JButton("Logout");
        logout.addActionListener(
                e -> dispose()
        );

        JPanel top = new JPanel(
                new BorderLayout()
        );

        JLabel title = new JLabel(
                " WEATHER-GUARD | WEATHER & DISASTER MANAGEMENT"
        );
        logout.setBackground(new Color(192, 57, 43));
        title.setForeground(new Color(25, 55, 90));
        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        top.add(
                title,
                BorderLayout.CENTER
        );

        top.add(
                logout,
                BorderLayout.EAST
        );


        add(
                top,
                BorderLayout.NORTH
        );

        add(
                tabs,
                BorderLayout.CENTER
        );
    }


    // ============================================================
    // CURRENT WEATHER TAB
    // ============================================================

    JPanel currentTab() {

        JPanel panel =
                new JPanel(
                        new BorderLayout(10, 10)
                );

        JPanel controls =
                new JPanel();

        controls.add(
                new JLabel("Indian City:")
        );

        controls.add(city);

        JButton getWeather =
                new JButton("Get Weather");

        controls.add(getWeather);

        panel.add(
                controls,
                BorderLayout.NORTH
        );
        getWeather.setBackground(new Color(230, 126, 34));
        getWeather.setForeground(Color.WHITE);

        current.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        17
                )
        );

        panel.add(
                current,
                BorderLayout.CENTER
        );


        getWeather.addActionListener(
                e -> loadCurrent()
        );

        return panel;
    }


    // ============================================================
    // FORECAST TAB
    // ============================================================

    JPanel forecastTab() {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );

        forecast.setEditable(false);

        forecast.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        13
                )
        );

        JButton loadForecast =
                new JButton(
                        "Load 3-Day Forecast + ML Prediction"
                );
        loadForecast.setBackground(new Color(52, 152, 219));
        loadForecast.setForeground(Color.WHITE);
        panel.add(
                loadForecast,
                BorderLayout.NORTH
        );

        panel.add(
                new JScrollPane(forecast),
                BorderLayout.CENTER
        );

        loadForecast.addActionListener(
                e -> loadForecast()
        );

        return panel;
    }

    // ============================================================
    // DISASTER ALERT TAB
    // ============================================================

    JPanel alertsTab() {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );

        alerts.setEditable(false);

        alerts.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        alerts.setText(
                "Load current weather to generate a risk assessment."
        );

        panel.add(
                new JScrollPane(alerts),
                BorderLayout.CENTER
        );

        return panel;
    }
    // ============================================================
    // ROLE GUIDELINES TAB
    // ============================================================

    JPanel roleGuidelinesTab() {

        JPanel panel =
                new JPanel(
                        new BorderLayout(10, 10)
                );

        JPanel top =
                new JPanel();
        top.setBackground(new Color(52, 152, 219));
        top.setForeground(Color.WHITE);
        top.add(
                new JLabel("Select Role:")
        );

        top.add(
                roleBox
        );

        JButton generate =
                new JButton(
                        "Generate Guidelines"
                );
        generate.setBackground(new Color(142, 68, 173));
        generate.setForeground(Color.WHITE);

        top.add(
                generate
        );

        panel.add(
                top,
                BorderLayout.NORTH
        );


        guidelineArea.setEditable(false);

        guidelineArea.setLineWrap(true);

        guidelineArea.setWrapStyleWord(true);

        guidelineArea.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        guidelineArea.setText(
                "Load current weather first.\n\n"
                        + "Then select a role and click "
                        + "\"Generate Guidelines\"."
        );

        panel.add(
                new JScrollPane(guidelineArea),
                BorderLayout.CENTER
        );


        generate.addActionListener(
                e -> generateRoleGuidelines()
        );

        return panel;
    }


    // ============================================================
    // GENERATE ROLE GUIDELINES
    // ============================================================

    void generateRoleGuidelines() {

        if (latestWeather == null) {

            guidelineArea.setText(
                    "Please load current weather first."
            );

            return;
        }


        String role =
                (String) roleBox.getSelectedItem();

        WeatherRecord r =
                latestWeather;


        StringBuilder text =
                new StringBuilder();


        // Current weather information

        text.append(
                "CURRENT WEATHER SITUATION\n"
        );

        text.append(
                "============================\n\n"
        );

        text.append(
                "Location: "
        ).append(
                r.city
        ).append("\n");

        text.append(
                "Temperature: "
        ).append(
                String.format(
                        "%.1f °C",
                        r.temperature
                )
        ).append("\n");

        text.append(
                "Humidity: "
        ).append(
                String.format(
                        "%.0f%%",
                        r.humidity
                )
        ).append("\n");

        text.append(
                "Wind: "
        ).append(
                String.format(
                        "%.1f m/s",
                        r.wind
                )
        ).append("\n");

        text.append(
                "Rain: "
        ).append(
                String.format(
                        "%.1f mm",
                        r.rain
                )
        ).append("\n");

        text.append(
                "Condition: "
        ).append(
                r.condition
        ).append("\n\n");


        text.append(
                "SELECTED ROLE: "
        ).append(
                role
        ).append("\n");

        text.append(
                "============================\n\n"
        );


        // Weather conditions

        String condition =
                r.condition.toLowerCase();

        boolean heavyRain =
                r.rain >= 15
                        || condition.contains("heavy rain");

        boolean thunder =
                condition.contains("thunderstorm");

        boolean strongWind =
                r.wind >= 15;

        boolean extremeHeat =
                r.temperature >= 40;


        // --------------------------------------------------------
        // GENERAL PUBLIC / STUDENT
        // --------------------------------------------------------

        if (role.equals("General Public")
                || role.equals("Student")) {

            text.append(
                    "IMMEDIATE ACTIONS\n\n"
            );


            if (heavyRain) {

                text.append(
                        "• Heavy rainfall detected.\n"
                );

                text.append(
                        "• Avoid low-lying and waterlogged areas.\n"
                );

                text.append(
                        "• Do not walk or drive through flowing water.\n"
                );

                text.append(
                        "• Stay indoors when possible.\n\n"
                );
            }


            if (thunder) {

                text.append(
                        "• Thunderstorm detected.\n"
                );

                text.append(
                        "• Stay inside a building or enclosed vehicle.\n"
                );

                text.append(
                        "• Avoid open fields and isolated trees.\n"
                );

                text.append(
                        "• Avoid unnecessary outdoor activity.\n\n"
                );
            }


            if (strongWind) {

                text.append(
                        "• Strong winds detected.\n"
                );

                text.append(
                        "• Stay away from weak structures.\n"
                );

                text.append(
                        "• Secure loose objects.\n\n"
                );
            }


            if (extremeHeat) {

                text.append(
                        "• Extreme heat detected.\n"
                );

                text.append(
                        "• Drink water regularly.\n"
                );

                text.append(
                        "• Avoid prolonged direct sunlight.\n"
                );

                text.append(
                        "• Check on elderly people and children.\n\n"
                );
            }


            if (!heavyRain
                    && !thunder
                    && !strongWind
                    && !extremeHeat) {

                text.append(
                        "• No major automatic weather-risk condition "
                                + "is currently detected.\n"
                );

                text.append(
                        "• Continue monitoring official advisories.\n\n"
                );
            }
        }


        // --------------------------------------------------------
        // FARMER
        // --------------------------------------------------------

        else if (role.equals("Farmer")) {

            text.append(
                    "FARMER ACTIONS\n\n"
            );

            text.append(
                    "• Monitor rainfall and temperature.\n"
            );

            text.append(
                    "• Keep field drainage channels clear.\n"
            );

            text.append(
                    "• Protect harvested crops.\n"
            );

            text.append(
                    "• Protect livestock from severe weather.\n"
            );


            if (heavyRain) {

                text.append(
                        "• Heavy rain detected: inspect drainage "
                                + "and avoid unnecessary field operations.\n"
                );
            }


            if (extremeHeat) {

                text.append(
                        "• Extreme heat detected: provide adequate "
                                + "water and shade for livestock and crops.\n"
                );
            }

            text.append("\n");
        }


        // --------------------------------------------------------
        // FISHERMAN
        // --------------------------------------------------------

        else if (role.equals("Fisherman")) {

            text.append(
                    "FISHERMAN ACTIONS\n\n"
            );

            text.append(
                    "• Check official marine and coastal warnings.\n"
            );

            text.append(
                    "• Do not depend only on this application "
                            + "for sea-safety decisions.\n"
            );


            if (strongWind
                    || thunder
                    || heavyRain) {

                text.append(
                        "• Current conditions indicate potentially "
                                + "unfavourable weather for outdoor "
                                + "or sea activity.\n"
                );
            }

            text.append("\n");
        }


        // --------------------------------------------------------
        // DEFENCE
        // --------------------------------------------------------

        else if (role.equals("Defence Personnel")) {

            text.append(
                    "DEFENCE WEATHER CONSIDERATIONS\n\n"
            );

            text.append(
                    "• Monitor visibility, rainfall and wind.\n"
            );

            text.append(
                    "• Consider weather effects on mobility "
                            + "and communication.\n"
            );

            text.append(
                    "• Maintain appropriate protective equipment.\n"
            );


            if (heavyRain) {

                text.append(
                        "• Heavy rain may affect roads, visibility "
                                + "and movement.\n"
                );
            }


            if (strongWind) {

                text.append(
                        "• Strong winds may affect temporary "
                                + "structures and outdoor activities.\n"
                );
            }

            text.append("\n");
        }


        // --------------------------------------------------------
        // EMERGENCY VOLUNTEER
        // --------------------------------------------------------

        else if (role.equals("Emergency Volunteer")) {

            text.append(
                    "EMERGENCY VOLUNTEER ACTIONS\n\n"
            );

            text.append(
                    "• Monitor official disaster alerts.\n"
            );

            text.append(
                    "• Help elderly people, children and "
                            + "vulnerable persons.\n"
            );

            text.append(
                    "• Keep emergency communication channels available.\n"
            );

            text.append(
                    "• Never attempt rescue beyond your training.\n\n"
            );
        }


        // --------------------------------------------------------
        // COMMUNITY / LOCAL ADMINISTRATION
        // --------------------------------------------------------

        else if (role.equals(
                "Community / Local Administration")) {

            text.append(
                    "COMMUNITY ACTIONS\n\n"
            );

            text.append(
                    "• Monitor official warnings.\n"
            );

            text.append(
                    "• Identify vulnerable households.\n"
            );

            text.append(
                    "• Keep evacuation routes clear.\n"
            );

            text.append(
                    "• Coordinate shelters and emergency communication.\n"
            );

            text.append(
                    "• Report blocked roads, flooding and "
                            + "damaged infrastructure.\n\n"
            );
        }


        // --------------------------------------------------------
        // ENVIRONMENTAL / SPACE MONITORING
        // --------------------------------------------------------

        else if (role.equals(
                "Environmental / Space Monitoring")) {

            text.append(
                    "ENVIRONMENTAL MONITORING\n\n"
            );

            text.append(
                    "• Monitor temperature, rainfall, cloud "
                            + "conditions and wind.\n"
            );

            text.append(
                    "• Compare current observations with "
                            + "forecast trends.\n"
            );

            text.append(
                    "• Use official satellite and meteorological "
                            + "products for operational decisions.\n"
            );

            text.append(
                    "• This application is an educational "
                            + "monitoring tool.\n\n"
            );
        }


        text.append(
                "IMPORTANT\n"
        );

        text.append(
                "These recommendations are educational and "
                        + "should not replace official government, "
                        + "IMD or disaster-management instructions."
        );


        guidelineArea.setText(
                text.toString()
        );
    }


    // ============================================================
    // DISASTER RESPONSE TAB
    // ============================================================

    JPanel disasterResponseTab() {

        JPanel panel =
                new JPanel(
                        new BorderLayout(10, 10)
                );


        JPanel top =
                new JPanel();


        top.add(
                new JLabel("Select Disaster:")
        );

        top.add(
                disasterBox
        );


        JButton show =
                new JButton(
                        "Show Response Guide"
                );

        top.add(show);


        panel.add(
                top,
                BorderLayout.NORTH
        );


        disasterArea.setEditable(false);

        disasterArea.setLineWrap(true);

        disasterArea.setWrapStyleWord(true);

        disasterArea.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );


        disasterArea.setText(
                "Select a disaster from the dropdown "
                        + "and click \"Show Response Guide\"."
        );


        panel.add(
                new JScrollPane(disasterArea),
                BorderLayout.CENTER
        );


        show.addActionListener(
                e -> showDisasterGuide()
        );


        return panel;
    }


    // ============================================================
    // DISASTER RESPONSE GUIDE
    // ============================================================

    void showDisasterGuide() {

        String disaster =
                (String) disasterBox.getSelectedItem();


        String text;


        switch (disaster) {

            case "Flood":

                text =
                        "FLOOD RESPONSE\n\n"

                                + "AS AN INDIVIDUAL\n"
                                + "• Move to safer or higher ground when advised.\n"
                                + "• Switch off electricity if it is safe to do so.\n"
                                + "• Avoid walking or driving through floodwater.\n"
                                + "• Keep emergency medicines and important documents ready.\n"
                                + "• Follow official evacuation instructions.\n\n"

                                + "AS A COMMUNITY\n"
                                + "• Keep drainage and evacuation routes clear.\n"
                                + "• Help elderly people, children and vulnerable persons.\n"
                                + "• Coordinate shelters and emergency communication.\n"
                                + "• Report blocked roads and dangerous flooding.\n";

                break;


            case "Flash Flood":

                text =
                        "FLASH FLOOD RESPONSE\n\n"

                                + "AS AN INDIVIDUAL\n"
                                + "• Move immediately to higher ground if flooding threatens.\n"
                                + "• Never attempt to cross rapidly moving water.\n"
                                + "• Do not stay in vehicles trapped by rising water.\n"
                                + "• Follow official evacuation instructions.\n\n"

                                + "AS A COMMUNITY\n"
                                + "• Warn nearby households quickly.\n"
                                + "• Keep vulnerable people away from flood channels.\n"
                                + "• Maintain clear evacuation routes.\n"
                                + "• Coordinate with trained emergency responders.\n";

                break;


            case "Cyclone":

                text =
                        "CYCLONE RESPONSE\n\n"

                                + "AS AN INDIVIDUAL\n"
                                + "• Monitor official cyclone warnings.\n"
                                + "• Stay indoors or move to an official shelter when instructed.\n"
                                + "• Secure loose objects before severe weather arrives.\n"
                                + "• Keep emergency supplies, water and medicines ready.\n"
                                + "• Avoid coastal areas during warnings.\n\n"

                                + "AS A COMMUNITY\n"
                                + "• Support planned evacuation.\n"
                                + "• Check on vulnerable households.\n"
                                + "• Keep roads and evacuation routes accessible.\n"
                                + "• Coordinate shelters and emergency communication.\n";

                break;


            case "Thunderstorm / Lightning":

                text =
                        "THUNDERSTORM / LIGHTNING RESPONSE\n\n"

                                + "AS AN INDIVIDUAL\n"
                                + "• Move indoors when thunder is heard.\n"
                                + "• Avoid open fields and isolated trees.\n"
                                + "• Stay away from exposed metal structures.\n"
                                + "• Avoid unnecessary outdoor activity during lightning.\n\n"

                                + "AS A COMMUNITY\n"
                                + "• Move outdoor activities indoors when warnings occur.\n"
                                + "• Warn people in open areas.\n"
                                + "• Protect vulnerable people from exposure.\n";

                break;


            case "Earthquake":

                text =
                        "EARTHQUAKE RESPONSE\n\n"

                                + "AS AN INDIVIDUAL\n"
                                + "• DROP, COVER and HOLD ON during shaking.\n"
                                + "• Stay away from windows and objects that may fall.\n"
                                + "• Do not use lifts during an earthquake.\n"
                                + "• After shaking, move carefully away from damaged structures.\n"
                                + "• Follow official instructions.\n\n"

                                + "AS A COMMUNITY\n"
                                + "• Check for injured people if it is safe.\n"
                                + "• Keep emergency routes accessible.\n"
                                + "• Do not enter severely damaged buildings.\n"
                                + "• Coordinate with trained rescue teams.\n";

                break;


            case "Landslide":

                text =
                        "LANDSLIDE RESPONSE\n\n"

                                + "AS AN INDIVIDUAL\n"
                                + "• Move away from slopes and known landslide zones when warned.\n"
                                + "• Watch for unusual cracks, falling rocks or sudden water changes.\n"
                                + "• Do not approach an active landslide.\n"
                                + "• Follow evacuation instructions.\n\n"

                                + "AS A COMMUNITY\n"
                                + "• Report slope movement and blocked roads.\n"
                                + "• Keep evacuation routes clear.\n"
                                + "• Help vulnerable residents evacuate safely.\n"
                                + "• Coordinate with local authorities.\n";

                break;


            case "Extreme Heat":

                text =
                        "EXTREME HEAT RESPONSE\n\n"

                                + "AS AN INDIVIDUAL\n"
                                + "• Drink water regularly.\n"
                                + "• Avoid prolonged exposure to direct sunlight.\n"
                                + "• Wear light and breathable clothing.\n"
                                + "• Check on elderly people and children.\n\n"

                                + "AS A COMMUNITY\n"
                                + "• Provide access to drinking water.\n"
                                + "• Check on vulnerable people.\n"
                                + "• Adjust outdoor activities where appropriate.\n"
                                + "• Follow official heat-wave advisories.\n";

                break;


            case "Drought":

                text =
                        "DROUGHT RESPONSE\n\n"

                                + "AS AN INDIVIDUAL\n"
                                + "• Use water carefully.\n"
                                + "• Avoid unnecessary water wastage.\n"
                                + "• Follow local water-use restrictions.\n\n"

                                + "AS A COMMUNITY\n"
                                + "• Promote water conservation.\n"
                                + "• Protect community water sources.\n"
                                + "• Coordinate agricultural water management.\n";

                break;


            case "Tsunami":

                text =
                        "TSUNAMI RESPONSE\n\n"

                                + "AS AN INDIVIDUAL\n"
                                + "• Move inland or to higher ground after an official warning.\n"
                                + "• Do not go to the coast to watch waves.\n"
                                + "• Follow evacuation routes.\n"
                                + "• Stay away from coastal areas until authorities give the all-clear.\n\n"

                                + "AS A COMMUNITY\n"
                                + "• Support rapid evacuation.\n"
                                + "• Keep coastal evacuation routes clear.\n"
                                + "• Assist vulnerable residents.\n";

                break;


            default:

                text =
                        "GENERAL EMERGENCY RESPONSE\n\n"

                                + "AS AN INDIVIDUAL\n"
                                + "• Stay calm.\n"
                                + "• Monitor official alerts.\n"
                                + "• Move away from immediate danger.\n"
                                + "• Help vulnerable people when safe.\n"
                                + "• Contact emergency services when necessary.\n\n"

                                + "AS A COMMUNITY\n"
                                + "• Coordinate with local authorities.\n"
                                + "• Help vulnerable households.\n"
                                + "• Keep emergency routes accessible.\n";
        }


        text +=
                "\n\nIMPORTANT:\n"
                        + "This is educational preparedness guidance. "
                        + "Follow official government and disaster-management "
                        + "instructions during an actual emergency.";


        disasterArea.setText(
                text
        );
    }


    // ============================================================
    // HELPLINES TAB
    // ============================================================

    JPanel helplineTab() {

        String text =
                "INDIA EMERGENCY & DISASTER HELPLINES\n\n"

                        + "Emergency Response: 112\n"
                        + "Police: 100\n"
                        + "Fire: 101\n"
                        + "Ambulance: 108\n"
                        + "Disaster Management: 1078\n\n"

                        + "IMPORTANT\n"
                        + "Use official government and emergency "
                        + "services during real emergencies.\n\n"

                        + "WeatherGuard is an educational project "
                        + "and does not replace official emergency "
                        + "warning systems.";

        return textTab(
                "INDIA EMERGENCY HELPLINES",
                text
        );
    }


    // ============================================================
    // GENERIC TEXT TAB
    // ============================================================

    JPanel textTab(
            String title,
            String text
    ) {

        JTextArea area =
                new JTextArea(text);

        area.setEditable(false);

        area.setLineWrap(true);

        area.setWrapStyleWord(true);

        area.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );


        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );


        JLabel heading =
                new JLabel(
                        title,
                        SwingConstants.CENTER
                );

        heading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );


        panel.add(
                heading,
                BorderLayout.NORTH
        );

        panel.add(
                new JScrollPane(area),
                BorderLayout.CENTER
        );


        return panel;
    }


    // ============================================================
    // LOAD CURRENT WEATHER
    // ============================================================

    void loadCurrent() {

        try {

            String selectedCity =
                    (String) city.getSelectedItem();


            JsonObject object =
                    api.current(selectedCity);


            WeatherRecord record =
                    api.record(
                            selectedCity,
                            object
                    );


            // Store latest weather
            latestWeather = record;


            // Save to file
            FileManager.save(record);


            double feelsLike =
                    object
                            .getAsJsonObject("main")
                            .get("feels_like")
                            .getAsDouble();


            current.setText(
                    "<html><center>"
                            + "<h1>" + selectedCity + "</h1>"
                            + "<h2>"
                            + String.format(
                            "%.1f °C",
                            record.temperature
                    )
                            + "</h2>"
                            + "<b>"
                            + record.condition
                            + "</b><br>"
                            + "Feels like: "
                            + String.format(
                            "%.1f °C",
                            feelsLike
                    )
                            + "<br>"
                            + "Humidity: "
                            + String.format(
                            "%.0f",
                            record.humidity
                    )
                            + "% &nbsp; "
                            + "Pressure: "
                            + record.pressure
                            + " hPa"
                            + "<br>"
                            + "Wind: "
                            + String.format(
                            "%.1f",
                            record.wind
                    )
                            + " m/s"
                            + "<br>"
                            + record.date
                            + "</center></html>"
            );


            // Update disaster alert
            alerts.setText(
                    risk(record)
            );


            // Update role guidelines
            generateRoleGuidelines();


        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Weather Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ============================================================
    // LOAD FORECAST
    // ============================================================

    void loadForecast() {

        try {

            String selectedCity =
                    (String) city.getSelectedItem();


            List<WeatherRecord> data =
                    api.forecastRecords(
                            selectedCity,
                            api.forecast(selectedCity)
                    );


            // Machine learning prediction
            double[] predictions =
                    MLPredictor.predict(
                            data,
                            3
                    );


            StringBuilder text =
                    new StringBuilder();


            text.append(
                    "OPENWEATHER 3-DAY FORECAST\n"
            );

            text.append(
                    "============================\n\n"
            );


            // Show forecast data

            for (
                    int i = 0;
                    i < Math.min(16, data.size());
                    i++
            ) {

                WeatherRecord record =
                        data.get(i);


                text.append(
                        String.format(
                                "%s  %6.1f°C  %5.0f%%  %s%n",
                                record.date,
                                record.temperature,
                                record.humidity,
                                record.condition
                        )
                );
            }


            // ML section

            text.append(
                    "\n\nMACHINE LEARNING TREND ESTIMATE\n"
            );

            text.append(
                    "============================\n\n"
            );

            text.append(
                    "The OpenWeather service provides "
                            + "the actual forecast values above.\n\n"
            );

            text.append(
                    "Our Java ML model uses simple "
                            + "linear regression to estimate "
                            + "the continuing temperature trend.\n\n"
            );


            for (
                    int i = 0;
                    i < predictions.length;
                    i++
            ) {

                int hours =
                        (i + 1) * 3;


                text.append(
                        String.format(
                                "After forecast horizon +%d hours : %.2f °C%n",
                                hours,
                                predictions[i]
                        )
                );
            }


            text.append(
                    "\nThese ML values are experimental "
                            + "trend estimates and are NOT official "
                            + "weather warnings."
            );


            forecast.setText(
                    text.toString()
            );


            // Update graph

            if (!data.isEmpty()) {

                chart.setData(
                        data.subList(
                                0,
                                Math.min(
                                        16,
                                        data.size()
                                )
                        ),
                        predictions
                );
            }


            // Update alert using first forecast record

            if (!data.isEmpty()) {

                alerts.setText(
                        risk(data.get(0))
                );
            }


        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Forecast Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ============================================================
    // WEATHER RISK ASSESSMENT
    // ============================================================

    String risk(
            WeatherRecord record
    ) {

        StringBuilder text =
                new StringBuilder();


        text.append(
                "WEATHER RISK ASSESSMENT - "
        );

        text.append(
                record.city
        );

        text.append(
                "\n\n"
        );


        boolean riskDetected =
                false;


        // Heat

        if (record.temperature >= 40) {

            text.append(
                    "HIGH HEAT RISK\n"
            );

            text.append(
                    "Temperature is extremely high.\n\n"
            );

            riskDetected = true;
        }


        // Heavy rain

        if (
                record.rain >= 15
                        || record.condition
                        .toLowerCase()
                        .contains("heavy rain")
        ) {

            text.append(
                    "HEAVY RAIN / FLOOD RISK\n"
            );

            text.append(
                    "Significant rainfall is detected.\n\n"
            );

            riskDetected = true;
        }


        // Wind

        if (record.wind >= 15) {

            text.append(
                    "HIGH WIND/CYCLONE RISK\n"
            );

            text.append(
                    "Strong wind conditions detected.\n\n"
            );

            riskDetected = true;
        }


        // Thunderstorm

        if (
                record.condition
                        .toLowerCase()
                        .contains("thunderstorm")
        ) {

            text.append(
                    "THUNDERSTORM RISK\n"
            );

            text.append(
                    "Thunderstorm conditions detected.\n\n"
            );

            riskDetected = true;
        }


        if (!riskDetected) {

            text.append(
                    "STATUS: NORMAL / "
                            + "NO MAJOR AUTOMATIC RISK FLAG\n"
            );
        } else {

            text.append(
                    "Recommended action:\n"
                            + "Follow official local weather "
                            + "and disaster-management advisories.\n"
            );
        }

        return text.toString();
    }


    // ============================================================
    // MAIN METHOD
    // ============================================================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(
                () -> new Login().setVisible(true)
        );
    }
}