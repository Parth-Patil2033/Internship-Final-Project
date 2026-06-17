package com.demo.entity;

public class Business {
	public void data() {
		
		Town t1 = new Town();
		//District
		//India => Maharashtra => Pune
		District d1 = new District("Pune", "Pune Division", null);
			
		//India => Tamil Nadu => Chennai
		District d2 = new District("Chennai", "Chennai District", null);
		
		//Vietnam => Ho Chi Minh City => VietnamDistrict
		District d3 = new District("VietnamDistrict","Central Business District", null);
		
		//Vietnam => Hanoi => Ba Dinh
		District d4 = new District("Ba Dinh", "Political Center", null);
		
		//Japan => Tokyo => Shinjuku
		District d5 = new District("Shinjuku", "Special Ward", null);
		
		//Japan => Osaka => Chuo-ku
		District d6 = new District("Chuo-ku", "Business District", null);
		
		//South Africa => Gauteng =>johannesburg
		District d7 = new District("Johannesburg","City of Johannesburg",null);
		
		//South Africa => Western Cape => Cape Town
		District d8 = new District("Cape Town","City of Cape Town",null);
			
		//Egypt => cairo => Heliopolis
		District d9 = new District("Heliopolis", "Cairo Governorate", null);
		
		//Egypt => Luxor => Karnak
		District d10 =new District("Karnak", "Luxor Governorate", null);
		
		//Nigeria => Lagos => Ikeja
		District d11 = new District("Ikeja", "Lagos State Capital", null);
		
		//Nigeria => Kano => Dala
		District d12 = new District("Dala",  "Kano Metropolitan", null);
		
		//United States => California => Los Angeles County
		District d13 = new District("Los Angeles County", "Southern California", null);
		
		//United States => New York => Manhattan
		District d14 = new District("Manhattan", "New York City", null);
		
		//Canada => Ontario =>Toronto
		District d15 = new District("Toronto", "Greater Toronto Area", null);
		
		//Canada => British Columbia => Vancouver
		District d16 = new District("Vancouver", "Metro Vancouver", null);
		
		//Mexico => Jalisco => Guadalajara
		District d17 = new District("Guadalajara", "Metropolitan Area", null);
		
		//Mexico => Yucatán => Mérida
		District d18 =District new District("Mérida", "Yucatán Peninsula", null);
		
		//Brazil => São Paulo => Campinas
		District d19 = new District("Campinas", "Interior of São Paulo", null);
		
		//Brazil => Amazonas =>Manaus
		District d20 = new District("Manaus", "Amazon Basin", null);
		
		//Argentina => Buenos Aires => La Plata
		District d21 = new District("La Plata","Buenos Aires Province",null);
		
		//Argentina => Mendoza =>San Rafael
		District d22 = new District("San Rafael", "Southern Mendoza", null);
		
		//Peru => Lima =>Miraflores
		District d23 = new District("Miraflores", "Metropolitan Lima", null);
		
		//Peru => Cusco => Urubamba
		District d24 = new District("Urubamba", "Sacred Valley", null);
		
		//Antractica => Ross Dependency =>scott Base
		District d25 = new District("scott Base", "Ross Island", null);
		
		//Antarctica => Adélie Land => Dumont d'Urville
		District d26 = new District("Dumont d'Urville",  "Terre Adélie", null);
		
		//Germany => Bavaria => Munich
		District d27 = new District("Munich", "Upper Bavaria", null);
		
		//Germany => Berlin  => Mitte
		District d28 = new District("Mitte", "Central Berlin", null);
		
		//France => Île-de-France => Paris
		District d29 = new District("Paris", "City Department", null);
		
		//France => Provence => Marseille
		District d30 = new District("Marseille", "Bouches-du-Rhône", null);
		
		//United Kingdom => England => Greater London
		District d31 = new District("Greater London", "South East England", null);
		
		//United Kingdom => Scotland =>Glasgow City
		District d32 = new District("Glasgow City", "Central Belt", null);
		
		
		
		
		
		//State
		//Asia => India		
		State s1 = new State("Maharashtra","Western India",);
		State s2 = new State("Tamil Nadu","Southern India",);
		
		//Asia => Vietnam
		State s3 = new State("Ho Chi Minh City","South East",);
		State s4 = new State("Hanoi","Red River Delta",);
		
		//Asia => Japan
		State s5 = new State("Tokyo","Kanto",);
		State s6 = new State("Osaka","Kansai",);
		
		//Africa => South Africa
		State s7 = new State("Gauteng", "Highveld",);
		State s8 = new State("Western Cape","Coastal South",);
		
		//Africa => Egypt
		State s9 = new State("Cairo","Lower Egypt",);
		State s10 = new State("Luxor","Upper Egypt",);
		
		//Africa => Nigeria
		State s11 = new State("Lagos","South West",);
		State s12= new State( "Kano","North West",);
		
		//North America => United states
		State s13 = new State("California","Pacific",);
		State s14 = new State("New York","Mid-Atlantic",);
		
		//North America => Canada
		State s15 = new State("Ontario","Central Canada",);
		State s16= new State("British Columbia","West Coast",);
		
		//North America => Mexico
		State s17 = new State("Jalisco","Western Mexico",);
		State s18 = new State("Yucatán","Gulf Coast",);
		
		//South America => Brazil
		State s19 = new State("São Paulo","Southeast",);
		State s20= new State("Amazonas", "North",);
		
		//South America => Argentina
		State s21 = new State("Buenos Aires","Pampas",);
		State s22 = new State("Mendoza","Cuyo",);
		
		//South America => Peru
		State s23 = new State("Lima", "Central Coast",);
		State s24 = new State("Cusco","Andean Highlands",);
		
		//Antarctica => Antarctica
		State s25 = new State("Ross Dependency","Antarctic Claim",);
		State s26 = new State("Adélie Land","Antarctic Claim",);
		
		//Europe => Germany
        State s27 = new State("Bavaria","South",);
        State s28 = new State("Berlin","East",);
        
        //Europe => France
        State s29 = new State("Île-de-France","North Central",);
        State s30 = new State("Provence", "South",);
        
        //Europe => United Kingdom
        State s31 = new State("England","Great Britain",);
        State s32 = new State("Scotland","Great Britain",);
        
        //Australia => Australia
        State s33 = new State("New South Wales","East Coast",);
        State s34 = new State("Western Australia","West Coast",);
        
        //Australia => New Zealand
        State s35 = new State("Auckland","North Island",);
        State s36 = new State("Canterbury","South Island",);
        
        //Australia => Samoa
        State s38 = new State("Tuamasaga","Upolu Island",);
        State s39 = new State("Savai'i","Savai'i Island",);
		
		
		//Countries
		//Asia
		Country cont = new Country("India", "Southern Asia",);
		Country cont = new Country("Vietnam", "South-Eastern Asia",);
		Country cont = new Country("Japan", "Eastern Asia",);
		
		//Africa
		Country cont = new Country("South Africa", "Southern Africa",);
		Country cont = new Country("Egypt", "Northern Africa",);
		Country cont = new Country("Nigeria", "Western Africa",);
		
		//North America
		Country cont = new Country("United States", "Northern America",);
		Country cont = new Country("Canada", "Northern America",);
		Country cont = new Country("Mexico", "Central America",);
		
		//South America
		Country cont = new Country("Brazil", "South America",);
		Country cont = new Country("Argentina", "South America",);
		Country cont = new Country("Peru", "South America",);
		
		//Antarctica
		Country cont = new Country("Antarctica", "Southern Polar Region",);
		
		//Europe
		Country cont = new Country("Germany", "Western Europe",);
		Country cont = new Country("France", "Western Europe",);
		Country cont = new Country("United Kingdom", "Northern Europe",);
		
		//Australia
		Country cont = new Country("Australia", "Australasia",);
		Country cont = new Country("New Zealand", "Australasia",);
		Country cont = new Country("Samoa", "Polynesia",);
		
		//Continent
		Continent con=new Continent("Asia", "Eastern Hemisphere",);
		Continent con=new Continent("Africa", "Eastern Hemisphere",);
		Continent con=new Continent("North America", "Western Hemisphere",);
		Continent con=new Continent("South America", "Western Hemisphere",);
		Continent con=new Continent("Antarctica", "Southern Hemisphere",);
		Continent con=new Continent("Europe", "Northern Hemisphere",);
		Continent con=new Continent("Australia", "Southern Hemisphere / Oceania",);

		
	}
}
