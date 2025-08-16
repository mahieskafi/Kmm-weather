import SwiftUI
import shared

struct ContentView: View {
    @StateObject private var viewModel: WeatherViewModelWrapper = DIContainer.shared.resolve(WeatherViewModelWrapper.self)!
    @State private var showResult: Bool = false
    @State private var city: String = ""

    var body: some View {
        if showResult, let weather = viewModel.weather {
            WeatherResultView(info: weather) {
                showResult = false
                viewModel.weather = nil
            }
        } else {
            CityInputView(city: $city, onSearch: {
                viewModel.fetchWeather(city: city)
                showResult = true
            })
        }
    }
}

struct CityInputView: View {
    @Binding var city: String
    var onSearch: () -> Void
    @State private var isLoading: Bool = false
    var body: some View {
        ZStack {
            LinearGradient(gradient: Gradient(colors: [Color.blue.opacity(0.6), Color.blue]), startPoint: .top, endPoint: .bottom)
                .ignoresSafeArea()
            VStack(spacing: 24) {
                Text("Enter city name")
                    .font(.title)
                    .fontWeight(.bold)
                    .foregroundColor(.white)
                TextField("City", text: $city)
                    .textFieldStyle(RoundedBorderTextFieldStyle())
                    .padding(.horizontal)
                Button(action: {
                    isLoading = true
                    onSearch()
                }) {
                    if isLoading {
                        ProgressView()
                            .progressViewStyle(CircularProgressViewStyle(tint: .white))
                            .frame(maxWidth: .infinity)
                            .padding()
                    } else {
                        Text("Get Weather")
                            .frame(maxWidth: .infinity)
                            .padding()
                    }
                }
                .background(Color.white.opacity(0.2))
                .foregroundColor(.white)
                .cornerRadius(8)
                .padding(.horizontal)
                .disabled(isLoading)
            }
            .padding(.horizontal, 32)
        }
        .onChange(of: city) { _ in
            isLoading = false
        }
    }
}

struct WeatherResultView: View {
    let info: WeatherInfo
    var onBack: () -> Void
    var body: some View {
        let (bgColors, iconName) = WeatherInfoView.backgroundAndIcon(for: info.description)
        NavigationView {
            ZStack {
                LinearGradient(gradient: Gradient(colors: bgColors), startPoint: .top, endPoint: .bottom)
                    .ignoresSafeArea()
                WeatherInfoView(info: info)
            }
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .navigationBarLeading) {
                    Button(action: onBack) {
                        Image(systemName: "chevron.left")
                            .foregroundColor(.white)
                    }
                }
                ToolbarItem(placement: .principal) {
                    Text("Weather Result")
                        .foregroundColor(.white)
                        .font(.headline)
                }
            }
        }
        .navigationViewStyle(StackNavigationViewStyle())
    }
}

struct WeatherInfoView: View {
    let info: WeatherInfo
    var body: some View {
        let (bgColors, iconName) = WeatherInfoView.backgroundAndIcon(for: info.description)
        VStack(spacing: 16) {
            Text(Date(), formatter: DateFormatter.fullDate)
                .font(.subheadline)
                .foregroundColor(.white)
            Text(Date(), formatter: DateFormatter.shortTime)
                .font(.system(size: 36, weight: .bold))
                .foregroundColor(.white)
            Text(info.cityName)
                .font(.headline)
                .foregroundColor(.white)
            Spacer().frame(height: 24)
            Image(systemName: iconName)
                .resizable()
                .scaledToFit()
                .frame(width: 120, height: 120)
                .foregroundColor(.white)
            Spacer().frame(height: 24)
            Text("\(Int(info.temperature))°")
                .font(.system(size: 64, weight: .bold))
                .foregroundColor(.white)
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity)
        .background(
            LinearGradient(gradient: Gradient(colors: bgColors), startPoint: .top, endPoint: .bottom)
        )
    }
    static func backgroundAndIcon(for description: String) -> ([Color], String) {
        let desc = description.lowercased()
        if desc.contains("clear") || desc.contains("sunny") {
            return ([Color.yellow.opacity(0.7), Color.purple.opacity(0.7)], "sun.max.fill")
        } else if desc.contains("cloud") {
            return ([Color.blue.opacity(0.7), Color.purple.opacity(0.7)], "cloud.fill")
        } else if desc.contains("rain") || desc.contains("thunderstorm") {
            return ([Color.blue.opacity(0.8), Color.gray.opacity(0.7)], "cloud.bolt.rain.fill")
        } else {
            return ([Color.blue.opacity(0.7), Color.purple.opacity(0.7)], "cloud.fill")
        }
    }
}

extension DateFormatter {
    static let fullDate: DateFormatter = {
        let formatter = DateFormatter()
        formatter.dateFormat = "EEEE, d'th' MMMM"
        return formatter
    }()
    static let shortTime: DateFormatter = {
        let formatter = DateFormatter()
        formatter.dateFormat = "h:mma"
        return formatter
    }()
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
